# Pinochle

A Java implementation of the two-player card game Pinochle, built as a university software engineering project. The application includes a JGameGrid-based interface, configurable game scenarios, automated play, bidding strategies, melding, trick-taking, scoring, and a cut-throat variant.

## Features

- Two-player Pinochle with bidding, trump selection, melding, tricks, and scoring
- Human, computer, and random decision paths for bidding and card selection
- Smart bidding and tricking strategies alongside simpler random strategies
- Original and additional meld rule sets
- Cut-throat setup with a stockpile, card exchange, and discard phase
- Property-driven scenarios for repeatable automated games
- JUnit coverage for the supplied game scenarios

## Requirements

- Java 18 or later
- A desktop environment capable of opening the JGameGrid window

Gradle is provided through the wrapper, so a separate Gradle installation is not required.

## Run The Game

From the repository root:

```powershell
.\gradlew.bat :app:run
```

The application entry point is `Driver`. It loads `properties/game2.properties` from the application resources by default. The window is used for interactive play; automated scenarios can run without manual input when `isAuto=true`.

## How The Game Works

1. **Deal and bid:** Each player receives a hand and bids for the right to choose the trump suit. Players raise the current bid or pass. The highest bidder becomes the declarer and selects trump.
2. **Meld:** Before trick play, each player reveals qualifying card combinations. Meld points depend on the configured rule set and are added to the player’s score.
3. **Play tricks:** The declarer leads the first trick. Players must follow the lead suit when possible. If they can beat the current winning card in that suit, they must do so; otherwise they may play any card they hold. A trump card beats a non-trump card, and the highest applicable rank wins the trick. The trick winner leads the next trick.
4. **Score cards:** The winner of each trick keeps its cards and scores their point values: aces are worth 11, tens 10, kings 4, queens 3, jacks 2, and nines 0. A nine in the trump suit is worth 10 points in this implementation.
5. **Resolve the bid:** At the end of the hand, the declarer’s meld and trick points are compared with the bid. The bid succeeds when the declarer reaches the bid amount; otherwise the bid is deducted from the declarer’s score. The opposing player keeps their earned points.

The standard game uses two copies of each suit and rank, for 48 cards total. In cut-throat mode, players also draw from a stockpile, exchange cards, and discard back to the target hand size before playing tricks.

### Win Condition

The game is won by the player with the higher final score after all tricks and bid resolution. A tie is possible when both players finish on the same score. In the supplied scenarios, the final result is reported in the game log with the final scores and winner index.

## Run Tests

```powershell
.\gradlew.bat test
```

The tests load scenarios from `app/src/test/resources/properties` and verify bidding, trump selection, melding, trick results, final scores, and cut-throat setup. Individual tests can be run with:

```powershell
.\gradlew.bat test --tests TestGame.testOriginal
.\gradlew.bat test --tests TestGame.testCutThroat
```

## Configuration

Game scenarios are Java `.properties` files under `app/src/main/resources/properties` or `app/src/test/resources/properties`. Important keys include:

| Key                                                | Purpose                                                      |
| -------------------------------------------------- | ------------------------------------------------------------ |
| `isAuto`                                           | Runs the scenario without human input when `true`            |
| `mode.cutthroat`                                   | Enables the cut-throat setup                                 |
| `melds.additional`                                 | Selects the additional meld rules                            |
| `players.bid_first`                                | Chooses the opening bidder: `human`, `computer`, or `random` |
| `players.0.smartbids`                              | Enables the smart bidding strategy for player 0              |
| `players.0.bids`, `players.1.bids`                 | Comma-separated scripted bids for automated scenarios        |
| `players.trump`                                    | Scripted trump suit, such as `C`                             |
| `players.0.initialcards`, `players.1.initialcards` | Scripted hands, using values such as `9H` and `1S`           |
| `players.0.cardsPlayed`, `players.1.cardsPlayed`   | Scripted trick play sequences                                |
| `players.0.extra_cards`, `players.1.extra_cards`   | Additional cut-throat cards                                  |
| `players.0.final_cards`, `players.1.final_cards`   | Final cut-throat hands when supplied                         |
| `thinkingTime`, `delayTime`                        | GUI timing values in milliseconds                            |

Cards use the project’s rank values (`9`, `10`, `11`, `12`, `13`, `1` for ace) followed by a suit shorthand (`S`, `H`, `D`, or `C`).

## Project Structure

```text
app/src/main/java/       Game rules, strategies, and application entry point
app/src/main/resources/  Runtime properties and sprite assets
app/src/test/java/       Scenario-based JUnit tests
app/src/test/resources/  Repeatable test configurations
app/lib/                 Local JGameGrid/JCardGame dependency
```

## Design Notes

The game is intentionally configuration-driven: the same engine can run an interactive match or a deterministic scenario for testing. Strategy implementations are interchangeable through the bidding, card-selection, discard, and tricking interfaces. Logical suits are represented by their suit shorthand so the two-card-deck representation remains consistent during trick play.

The current application is a desktop GUI rather than a headless game engine or networked multiplayer service. Some interactive paths require a display and user input, while the automated property files provide the most convenient way to demonstrate and regression-test the rules.
