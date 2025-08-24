After I added the Rectangles and LooseTriangles class, I noticed there was a lot of the same code
that could be abstracted so I moved a lot of my code in the PokerTriangles class in homework 2 to
an abstract class called PokerPolygonsBase class. I then had PokerTriangles inherit from
PokerPolygonsBase and override any methods that were different like getScore(). I did the same for
PokerRectangles, inheriting from PokerPolygonsBase and overriding methods that were different and
also adding a field for the width of the board. For LoosePokerTriangles, since this class is a
PokerTriangles, I inherited from the PokerTriangles class and overrode the methods that differed. 

For the view, I did the same thing, creating an abstract class with the method render() because
PokerRectanglesTextualView and PokerTrianglesTextualView had the same method for those. And then in
each respective class, I had each inherit from PokerPolygonsBaseTextualView and override the
toString() method. 

Regarding design of my model in homework 2, I changed the suits field in my PokerCard class to an 
enumeration because I was originally throwing an IllegalArgumentException at 
runtime instead. I was also going to change the rank field to an enumeration but when I did that, it
broke a lot of my code and tests so I decided to just keep that and make a note for future 
assignments to use enumerations. 