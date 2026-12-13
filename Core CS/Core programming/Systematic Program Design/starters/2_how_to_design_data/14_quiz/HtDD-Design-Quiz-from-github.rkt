;; The first three lines of this file were inserted by DrRacket. They record metadata
;; about the language level of this file in a form that our tools can easily process.
#reader(lib "htdp-beginner-reader.ss" "lang")((modname HtDD-Design-Quiz-from-github) (read-case-sensitive #t) (teachpacks ()) (htdp-settings #(#t constructor repeating-decimal #f #t none #f () #f)))
;; The first three lines of this file were inserted by DrRacket. They record metadata
;; about the language level of this file in a form that our tools can easily process.
;#reader(lib "htdp-beginner-reader.ss" "lang")((modname HtDDDesignQuiz) (read-case-sensitive #t) (teachpacks ()) (htdp-settings #(#t constructor repeating-decimal #f #t none #f () #f)))
;; HtDD Design Quiz

;; Age is Natural
;; interp. the age of a person in years
(define A0 18)
(define A1 25)

#;
(define (fn-for-age a)
  (... a))

;; Template rules used:
;; - atomic non-distinct: Natural

;Problem 1:
;
;Consider the above data definition for the age of a person.
;
;Design a function called teenager? that determines whether a person
;of a particular age is a teenager (i.e., between the ages of 13 and 19).

;; Age -> Boolean
;; Produces true if age is between 13 and 19.

(check-expect (teenager? 12) false)
(check-expect (teenager? 13) true)
(check-expect (teenager? 15) true)
(check-expect (teenager? 19) true)
(check-expect (teenager? 20) false)

;(define (teenager? a) true) ;stub

;<use template from Age>

(define (teenager? a)
  (and (>= a 13) (<= a 19)))


;Problem 2:
;
;Design a data definition called MonthAge to represent a person's age
;in months.

;; MonthAge is Natural
;; interp. The age of person in months.

(define Age1 12)
(define Age2 200)
#;
(define (fn-for-month-age ma)
  (... ma))

;; Template rules used:
;; - atomic non-distinct: Natural


;Problem 3:
;
;Design a function called months-old that takes a person's age in years 
;and yields that person's age in months.

;; Natural -> Natural
;; Produces person's age in months.

(check-expect (months-old 1) 12)
(check-expect (months-old 2) 24)
(check-expect (months-old 12) 144)

;(define (months-old y) 12) ;stub
#;
(define (months-old y)
  (... y))

(define (months-old y)
  (* 12 y))


;Problem 4:
;
;Consider a video game where you need to represent the health of your
;character. The only thing that matters about their health is:
;
;  - if they are dead (which is shockingly poor health)
;  - if they are alive then they can have 0 or more extra lives
;
;Design a data definition called Health to represent the health of your
;character.
;
;Design a function called increase-health that allows you to increase the
;lives of a character.  The function should only increase the lives
;of the character if the character is not dead, otherwise the character
;remains dead.

;; ================

;; Data definition:

;; Health is one of:
;; - "dead"
;; - Natural

;; interp.
;;    The health of character in the video game.
;;    dead means a dead player.
;;    Natural means number of lives left for the player.

(define H1 "dead")
(define H2 5)
#;
(define (fn-for-health h)
  (cond [(string? h) (...)]
        [else (... h)]))

;; Templates rules used:
;; - one of: 2 cases
;; - atomic distinct: "dead"
;; - atomic non-distinct: Natural

;; ================

;; Function:

;; Health -> Health
;; Increases lives of a character if not dead.

(check-expect (increase-health "dead") "dead")
(check-expect (increase-health 0) 1)
(check-expect (increase-health 1) 2)

;(define (increase-health h) 5) ;stub

;<use template from Health>

(define (increase-health h)
  (cond [(string? h) "dead"]
        [else (add1 h)]))