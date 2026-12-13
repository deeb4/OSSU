;; The first three lines of this file were inserted by DrRacket. They record metadata
;; about the language level of this file in a form that our tools can easily process.
#reader(lib "htdp-beginner-reader.ss" "lang")((modname list) (read-case-sensitive #t) (teachpacks ()) (htdp-settings #(#t constructor repeating-decimal #f #t none #f () #f)))
(require 2htdp/image)

empty

(cons "Flames" empty)

(define L1 (cons "Water" (cons "Flames" empty)))

(define L2 (cons (string-append "Ah" "med") (cons "Flames" (cons "Water" empty))))

(define L3 (cons (square 10 "solid" "red")
                 (cons (triangle 20 "solid" "green")
                       empty)))

(first L1)
(first (rest L3))

(empty? empty)
(empty? L1)

(cons "a" (cons (string-append "b" "c") (cons "d" empty)))