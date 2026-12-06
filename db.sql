CREATE DATABASE IF NOT EXISTS `reviews_book_backend_modify`;
USE `reviews_book_backend_modify`;

CREATE TABLE IF NOT EXISTS `users` (
    `uid` int NOT NULL AUTO_INCREMENT,
    `username` varchar(255) DEFAULT NULL,
    `password` varchar(255) DEFAULT NULL,
    `authorities` varchar(255) DEFAULT 'USER',
    PRIMARY KEY (`uid`),
    UNIQUE KEY `password` (`password`),
    UNIQUE KEY `username` (`username`)
    ) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `users` (`uid`, `username`, `password`, `authorities`) VALUES
                                                                       (3, 'alex@outlook.co.th', '$2a$12$q2gYU82iToIf50M1lLnineje/L/FUHDMex80wTLCDwEH0gsVLwodi', 'USER'),
                                                                       (4, 'admin@outlook.co.th', '$2a$12$zr.5Lz5xqNWBh2T0N.sTG.VMw2GXnkbBSb4wz8iLrhp.LT/lFifA6', 'ADMIN'),
                                                                       (5, 'peter@outlook.co.th', '$2a$12$R/2hRtVWsyxg9wnKUciZ1OiZuO24I73IzjW1t3T9EKwolA3n9Ence', 'USER'),
                                                                       (7, 'jack@outlook.co.th', '$2a$10$m46tXoKk78nb92IihGTCjuBDPS.GStbtL5wcViNv/3TVPTsV5UV6q', 'USER'),
                                                                       (12, 'kevin@outlook.co.th', '$2a$10$tiz8oBowO5VbQ1i7KpFNn.qTRvRu7WBfGv5IQAWqCh8.gKpwTQSa2', 'USER'),
                                                                       (13, 'johny_bone@outlook.co.th', '$2a$10$hdYa5EUXef9aZ6AynWv9deCWe432/ADf87HDYHHayGb/xuRnTjz5.', 'USER');

CREATE TABLE IF NOT EXISTS `book_types` (
    `btid` int NOT NULL AUTO_INCREMENT,
    `type` varchar(255) DEFAULT NULL,
    PRIMARY KEY (`btid`)
    ) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb3;

INSERT INTO `book_types` (`btid`, `type`) VALUES
                                              (1, 'Drama'),
                                              (2, 'Humor'),
                                              (3, 'Romance novel'),
                                              (4, 'Horror');

CREATE TABLE IF NOT EXISTS `books` (
    `bid` int NOT NULL AUTO_INCREMENT,
    `title` varchar(255) DEFAULT NULL,
    `description` varchar(500) DEFAULT NULL,
    `price` decimal(6,2) DEFAULT NULL,
    `image` varchar(255) DEFAULT NULL,
    `btid` int NOT NULL,
    PRIMARY KEY (`bid`),
    KEY `book_types_fk` (`btid`),
    CONSTRAINT `book_types_fk` FOREIGN KEY (`btid`) REFERENCES `book_types` (`btid`)
    ) ENGINE=InnoDB AUTO_INCREMENT=27 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `books` (`bid`, `title`, `description`, `price`, `image`, `btid`) VALUES
                                                                                  (1, 'The Kite Runner', '1970s Afghanistan: Twelve-year-old Amir is desperate to win the local kite-fighting tournament and his loyal friend Hassan promises to help him', 650.00, 'http://thitikorn-nupan.com/assets/books/1001.jpg', 1),
                                                                                  (2, 'My Sister’s Keeper', '1970s ANew York Times best-selling author Jodi Picoult is widely acclaimed for her keen insights into the hearts and minds of real people', 350.00, 'http://thitikorn-nupan.com/assets/books/1002.jpg', 1),
                                                                                  (3, 'Humor Me', 'A love letter to the New York City stand-up scene, as told by a charmingly jaded assistant at a late-night talk show―for fans of Romantic Comedy by Curtis Sittenfeld', 450.00, 'http://thitikorn-nupan.com/assets/books/1003.jpg', 2),
                                                                                  (4, 'Finding Humor in the Oddest Places', 'Follow New York Times bestselling author Mary Roach -- but be careful not to trip -- as she weaves through personal anecdotes and everyday musings riddled with her uncanny wit and amazingly analytical eye', 550.00, 'http://thitikorn-nupan.com/assets/books/1004.jpg', 2),
                                                                                  (5, 'Let Freedom Ring', 'I shouldn’t be spending my time daydreaming about all the ways he could make me blush, but I can’t help myself.', 550.00, 'http://thitikorn-nupan.com/assets/books/1005.jpg', 3),
                                                                                  (6, 'The Amityville Horror', 'In December 1975, the Lutz family moved into their dream home, the same home where Ronald DeFeo had murdered his parents, brothers and sisters just one year earlier.', 750.00, 'http://thitikorn-nupan.com/assets/books/1006.jpg', 4),
                                                                                  (7, 'The Drama of the Gifted Child', 'Why are many of the most successful people plagued by feelings of emptiness and alienation? This wise and profound book has provided millions of readers with an answer', 285.00, 'http://thitikorn-nupan.com/assets/books/1007.jpg', 1),
                                                                                  (8, 'Dungeons and Drama', 'When it comes to romance, sometimes it doesn\'t hurt to play games. A fun YA romcom full of fake dating hijinks!', 565.00, 'http://thitikorn-nupan.com/assets/books/1008.jpg', 1),
	(9, 'A Global Search for What Makes', 'Part road-trip comedy and part social science experiment, a scientist and a journalist detail their epic quest to discover the secret behind what makes things funny.', 650.00, 'http://thitikorn-nupan.com/assets/books/1009.jpg', 2),
	(10, 'And Here\'s the Kicker', 'Writers who specialize in humor, who make a career out of entertaining strangers with words, are a notoriously intelligent and quirky lot. In this entertaining and inspirational book you\'ll hear from 21 top humor writers as they discuss the comedy writing process', 550.00, 'http://thitikorn-nupan.com/assets/books/1010.jpg', 2),
	(11, 'My Mechanical Romance', 'Bel would rather die than think about the future. College apps? You’re funny. Extracurriculars? Not a chance. But when she accidentally reveals a talent for engineering at school, she’s basically forced into joining the robotics club. Even worse? All the boys ignore Bel—and Neelam, the only other girl on the team, doesn\'t seem to like her either.', 700.00, 'http://thitikorn-nupan.com/assets/books/1011.jpg', 3),
                                                                                  (12, 'Romancing the Duke', 'In the first in Tessa Dare\'s captivating Castles Ever After series, a mysterious fortress is the setting for an unlikely love . . .', 655.00, 'http://thitikorn-nupan.com/assets/books/1012.jpg', 3),
	(13, 'Nine Rules to Break When Romancing a Rake', 'A lady does not smoke cheroot. She does not ride astride. She does not fence or attend duels. She does not fire a pistol, and she never gambles at a gentlemen\'s club.', 490.00, 'http://thitikorn-nupan.com/assets/books/1013.jpg', 3),
                                                                                  (14, 'Horror Movie', 'A chilling twist on the “cursed film” genre from the bestselling author of The Pallbearers Club and The Cabin at the End of the World.', 560.00, 'http://thitikorn-nupan.com/assets/books/1014.jpg', 4),
                                                                                  (15, 'The Best of H.P. Lovecraft: Bloodcurdling', 'H.P. Lovecraft has yet to be surpassed as the twentieth century’s greatest practitioner of the classic horror tale.”—Stephen King', 670.00, 'http://thitikorn-nupan.com/assets/books/1015.jpg', 4),
                                                                                  (16, 'Uzumaki: Spiral into Horror', 'Shortly after Shuichi Saito\'s father becomes obsessed with spiral patterns, he dies mysteriously, his body positioned in the shape of a twisted coil, and soon the entire town is afflicted with a snail-like disease. A Graphic Novel. Original.', 550.00, 'http://thitikorn-nupan.com/assets/books/1016.jpg', 4),
	(19, 'Eat the Ones You Love', 'During a grocery run to her local shopping center, Shell Pine sees a ‘HELP NEEDED’ sign in a flower shop window. She’s just left her fiancé, lost her job, and moved home to her parents’ house. She has to make a change and bring some good into her life, so she goes inside and takes a chance', 350.50, 'http://thitikorn-nupan.com/assets/books/fTwj25AX-1018.jpg', 4),
	(20, 'The Devils', 'Brother Diaz has been summoned to the Sacred City, where he is certain a commendation and grand holy assignment awaits him. But his new flock is made up of unrepentant murderers, practitioners of ghastly magic, and outright monsters. The mission he is tasked with will require bloody measures from them all in order to achieve its righteous ends.', 450.50, 'http://thitikorn-nupan.com/assets/books/VRVPdO0e-1019.jpg', 4),
	(21, 'One Golden Summer', 'A radiant escape to the lake from #1 New York Times bestselling author of Every Summer After and This Summer Will Be Different.\n', 350.50, 'http://thitikorn-nupan.com/assets/books/POi47J08-1020.jpg', 3),
	(22, 'Great Big Beautiful Life', 'Two writers compete for the chance to tell the larger-than-life story of a woman with more than a couple of plot twists up her sleeve in this dazzling and sweeping new novel from Emily Henry.\n', 450.50, 'http://thitikorn-nupan.com/assets/books/OtvDTj7h-1021.jpg', 3),
	(23, 'Riding the High', 'In the steamy third novel in the Silver Pines Ranch series, a newly appointed sheriff and a congressman’s daughter must keep their impulsive Vegas nuptials hidden to protect their reputations—but what happens in Vegas rarely remains secret.', 400.00, 'http://thitikorn-nupan.com/assets/books/kiJMas3h-1022.jpg', 2),
	(24, 'Change of Hart', 'In this spicy romance from the author of Alive and Wells and Seeing Red, a jaded woman reluctantly returns to her hometown—and to the cowboy who broke her heart and drove her away.', 350.01, 'http://thitikorn-nupan.com/assets/books/cC9UJKjP-1023.jpg', 2),
	(25, 'Ride the Sky', 'A sizzling cowboy, heroine-in-danger romance by Amazon top 50 bestselling author, Ava Hunter.', 400.01, 'http://thitikorn-nupan.com/assets/books/rcEtthf2-1024.jpg', 2),
	(26, 'Awake in the Floating City', 'An utterly transporting debut novel about the unexpected relationship between an artist and the 130-year-old woman she cares for—two of the last people living in a flooded San Francisco of the future, the home neither is ready to leave.', 450.50, 'http://thitikorn-nupan.com/assets/books/0eKfD9SC-1025.jpg', 2);



CREATE TABLE IF NOT EXISTS `reviews` (
  `rid` int NOT NULL AUTO_INCREMENT,
  `comment` text,
  `rating` decimal(2,1) DEFAULT NULL,
  `datetime` int DEFAULT NULL,
  `bid` int NOT NULL,
  `uid` int NOT NULL,
  PRIMARY KEY (`rid`),
  KEY `reviews_books_bid_fk` (`bid`),
  KEY `users_uid_fk` (`uid`),
  CONSTRAINT `reviews_books_bid_fk` FOREIGN KEY (`bid`) REFERENCES `books` (`bid`),
  CONSTRAINT `users_uid_fk` FOREIGN KEY (`uid`) REFERENCES `users` (`uid`)
) ENGINE=InnoDB AUTO_INCREMENT=97 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `reviews` (`rid`, `comment`, `rating`, `datetime`, `bid`, `uid`) VALUES
	(18, 'Good book!', 3.1, 1730118607, 3, 3),
	(19, 'Wash my time !', 0.1, 1730118607, 4, 3),
	(22, 'Good book. i recommend you have to buy! you\'ll love it', 4.2, 1730440290, 7, 5),
                                                                                  (25, 'All the best!  All the best!', 4.3, 1730440719, 9, 5),
                                                                                  (27, 'Only one in my heard', 4.3, 1730440719, 9, 3),
                                                                                  (34, 'The bestest on the world', 4.1, 1730440828, 16, 5),
                                                                                  (35, 'Make me cries', 4.1, 1730440828, 16, 5),
                                                                                  (37, 'Easy to read', 4.9, 1730440828, 6, 3),
                                                                                  (38, 'Perfect story.', 3.6, 1730554161, 2, 3),
                                                                                  (41, 'Nice one of my book.', 4.8, 1730554436, 1, 3),
                                                                                  (42, 'All the best', 4.3, 1730554529, 12, 3),
                                                                                  (47, 'Real bad', 0.1, 1730558476, 1, 5),
                                                                                  (48, 'Good story.', 4.7, 1730558546, 1, 5),
                                                                                  (63, 'Real Shit', 3.9, 1751279913, 8, 4),
                                                                                  (64, 'Love it.', 4.1, 1751283498, 8, 4),
                                                                                  (65, 'Real Shit.', 4.3, 1751283587, 7, 3),
                                                                                  (66, 'i love this.', 4.1, 1751283830, 7, 3),
                                                                                  (67, 'how to by it.', 3.1, 1751283866, 7, 3),
                                                                                  (69, 'Bad ass.', 3.9, 1751284063, 7, 3),
                                                                                  (70, 'Real bad', 1.0, 1751284108, 7, 3),
                                                                                  (71, 'Crazy book.', 1.3, 1751284188, 7, 3),
                                                                                  (72, 'Fucking book.', 0.3, 1751284250, 7, 3),
                                                                                  (73, 'Crazy Book. ', 3.2, 1751284446, 14, 5),
                                                                                  (74, 'Love this shit.', 1.1, 1751284458, 14, 5),
                                                                                  (75, 'Real shit', 3.3, 1751284497, 14, 5),
                                                                                  (76, 'How to buy this.', 4.2, 1751284530, 14, 5),
                                                                                  (77, 'Love it.', 4.2, 1751284543, 14, 5),
                                                                                  (78, 'Love this.', 3.6, 1751284589, 10, 5),
                                                                                  (79, 'Bad ass', 0.1, 1751284651, 10, 5),
                                                                                  (80, 'Real shit.', 2.3, 1751284799, 1, 5),
                                                                                  (82, 'Fucking shit.', 0.3, 1751284967, 1, 5),
                                                                                  (83, 'Hate it.', 4.3, 1751285093, 1, 5),
                                                                                  (84, 'Fucking bad.', 3.9, 1751299797, 19, 4),
                                                                                  (85, 'Bes of all time.', 4.7, 1751340451, 1, 5),
                                                                                  (88, 'How good it is!', 4.7, 1751353086, 12, 5),
                                                                                  (89, 'Wow x2.', 4.1, 1751353193, 21, 5),
                                                                                  (90, 'Real shit.', 0.1, 1751353337, 1, 4),
                                                                                  (92, 'Real bad.', 1.2, 1751447630, 1, 13),
                                                                                  (94, 'Fuck', 5.0, 1752120049, 1, 4),
                                                                                  (96, 'One of the best.', 1.1, 1752121792, 5, 3);




