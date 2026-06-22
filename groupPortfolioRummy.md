# On-Campus Group

## The names and email addresses of your group

athoma77@myune.edu.au
gkuttuka@myune.edu.au
kpatel9@myune.edu.au
mmoyo2@myune.edu.au
bneupane@myune.edu.au

## Description and Demo video

A short description of what your group did

Since the group was formed in the early trimester break, we planned one day in a week to hold our main meeting.
As a Group, we had came up with the plan to come to campus library and meet at Friday from 12pm. We treated the meeting
as a mendatory and with high priority.

In the first meeting, we discussed a lot and agreed to develop the game rummy.

In the following meeting, we had stated focusing on the coding espact of the project.
We had came up with the idea to create a basic UML diagram and assign each entity/class to each memeber of the group,
to work on it on our own time on the local machine. 

Which memeber worked on which class:

Ishant      :        Suit, ComputerPlayer
Mhlengi     :        Card, number
Krish       :        Main (GUI), Table, and Hand
George      :        Deck, DroppedCards
Abhilash    :        MainPile, Player



## The demo video and code walk through

<iframe id="kaltura_player" src="https://cdnapisec.kaltura.com/p/424421/sp/42442100/embedIframeJs/uiconf_id/7033932/partner_id/424421?iframeembed=true&playerId=kaltura_player&entry_id=1_l4f4lt6n&flashvars[streamerType]=auto&amp;flashvars[localizationCode]=en&amp;flashvars[sideBarContainer.plugin]=true&amp;flashvars[sideBarContainer.position]=left&amp;flashvars[sideBarContainer.clickToClose]=true&amp;flashvars[chapters.plugin]=true&amp;flashvars[chapters.layout]=vertical&amp;flashvars[chapters.thumbnailRotator]=false&amp;flashvars[streamSelector.plugin]=true&amp;flashvars[EmbedPlayer.SpinnerTarget]=videoHolder&amp;flashvars[dualScreen.plugin]=true&amp;flashvars[hotspots.plugin]=1&amp;flashvars[Kaltura.addCrossoriginToIframe]=true&amp;&wid=1_tnseea8q" width="480" height="270" allowfullscreen webkitallowfullscreen mozAllowFullScreen allow="autoplay *; fullscreen *; encrypted-media *" sandbox="allow-downloads allow-forms allow-same-origin allow-scripts allow-top-navigation allow-pointer-lock allow-popups allow-modals allow-orientation-lock allow-popups-to-escape-sandbox allow-presentation allow-top-navigation-by-user-activation" frameborder="0" title="COSC220 Demo Video"></iframe>

<iframe id="kaltura_player" src="https://cdnapisec.kaltura.com/p/424421/sp/42442100/embedIframeJs/uiconf_id/7033932/partner_id/424421?iframeembed=true&playerId=kaltura_player&entry_id=1_ghe7vm4r&flashvars[streamerType]=auto&amp;flashvars[localizationCode]=en&amp;flashvars[sideBarContainer.plugin]=true&amp;flashvars[sideBarContainer.position]=left&amp;flashvars[sideBarContainer.clickToClose]=true&amp;flashvars[chapters.plugin]=true&amp;flashvars[chapters.layout]=vertical&amp;flashvars[chapters.thumbnailRotator]=false&amp;flashvars[streamSelector.plugin]=true&amp;flashvars[EmbedPlayer.SpinnerTarget]=videoHolder&amp;flashvars[dualScreen.plugin]=true&amp;flashvars[hotspots.plugin]=1&amp;flashvars[Kaltura.addCrossoriginToIframe]=true&amp;&wid=1_rumn573y" width="480" height="270" allowfullscreen webkitallowfullscreen mozAllowFullScreen allow="autoplay *; fullscreen *; encrypted-media *" sandbox="allow-downloads allow-forms allow-same-origin allow-scripts allow-top-navigation allow-pointer-lock allow-popups allow-modals allow-orientation-lock allow-popups-to-escape-sandbox allow-presentation allow-top-navigation-by-user-activation" frameborder="0" title="Code Walk Through"></iframe>

## A description of any difficulties you had to overcome

When developing the logic of the game, the whole group was stuck on an indexOutOFBounds exception for atleast 2 days.
That wa sthe biggest difficulties we faced when developing the game.
After the first day, the group planned that the problem should be given to one person to try to figure it
out while the others would move on to try to enhance the other aspect of the project (e.g, wiki, portfolio)
Upon everyones agreement, the problem was given to me (Krish Patel) to solve. 

In the code when we called the makeComputerMove() method in Table class, we would get the indexOutOfBounds exception.
After printing so many variables in the debugging tool, I found that the hand instance in ComputerPlayer class
is abosultety empty everytime. But there were suppose to be 10 Card objects in it. So if I used the methods from Hand class on the Hand instance from the ComputerPlayer class (e.g., 
class Hand {
    public void showHand() {...}
}

class ComputerPlayer {
    private Hand hand;
}

ComputerPlayer cp = new ComputerPlayer;
cp.hand.showHand();
// this is what I am referring to. calling the Hand method on the hand instance that is defined in the computerPlayer class.
// The code: 'cp.hand.showHand();' suppose to output ArrayList<Card> with the size of 10.

)
It always returned an empty ArrayList<Card>.
After doing a lot of debugging and experients, i realised that if i used the Players class method instead of Hand class method, it always gave me the output I wanted. Which was to get the hand of the computer.


## A link to your wiki pages (especially features):

Group page: https://gitlab.une.edu.au/cosc220-2023/classproject/-/wikis/Rummy
Main Features: https://gitlab.une.edu.au/cosc220-2023/classproject/-/wikis/Rummy#main-features-that-was-implemented

## Your group branch name

Group branch: rummy2

All commits, however, have not been merged into master as our code in the client and server is not compatible
to communicate with eachother.

I did create my own seperate and personal branch called final_test_branch to try to learn and use the base code in client, 
common, and server side to create my own code in each platform and get them to communicate with eachother.

## Your issue number (or numbers)

https://gitlab.une.edu.au/cosc220-2023/classproject/-/issues/64
https://gitlab.une.edu.au/cosc220-2023/classproject/-/issues/198
https://gitlab.une.edu.au/cosc220-2023/classproject/-/issues/220
https://gitlab.une.edu.au/cosc220-2023/classproject/-/issues/225
https://gitlab.une.edu.au/cosc220-2023/classproject/-/issues/229
https://gitlab.une.edu.au/cosc220-2023/classproject/-/issues/241
https://gitlab.une.edu.au/cosc220-2023/classproject/-/issues/216
https://gitlab.une.edu.au/cosc220-2023/classproject/-/issues/219
https://gitlab.une.edu.au/cosc220-2023/classproject/-/issues/223
https://gitlab.une.edu.au/cosc220-2023/classproject/-/issues/224


## A list of the main classes you have worked on

The 'Rummy' in the Client the GUI aspect.
The 'Table' in the Server.
The 'Hand' in the Server.

I have also a testing branch called final_test_branch, where I tried my best to learn how to write client
and server code and how to send renderingPackages and CommandPackages. But I was enable to get the full grasp of it.

## A list of the tests you have created

Link to the code on GitLab
https://gitlab.une.edu.au/cosc220-2023/classproject/-/blob/rummy2/javaprojects/server/src/test/java/minigames/server/rummy/rummytests.java?ref_type=heads
Our code is in rummy2 branch and haven't merged to main branch for good reasons

The test methods: getHandCardAtIndexTest() and tableTest() is created by me as I have done those two classes


## Notes

All the group members did provide code on the project but our failure was to understand the Java API. And although our code works on a integrated platform such as IDEA, we were unable to complete the functioning of the program on the server.
Ishant Neupane, one of a our teammates did not have an access to gitlab until the final days and the unit coordinator was informed of our situation. His code was commited by me and are in between the tags "Ishant_code_start" and "Ishant_code_finish".
