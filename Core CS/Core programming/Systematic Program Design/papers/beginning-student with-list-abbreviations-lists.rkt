;; The first three lines of this file were inserted by DrRacket. They record metadata
;; about the language level of this file in a form that our tools can easily process.
#reader(lib "htdp-beginner-abbr-reader.ss" "lang")((modname |Beginning Student with List Abbreviations lists|) (read-case-sensitive #t) (teachpacks ()) (htdp-settings #(#t constructor repeating-decimal #f #t none #f () #f)))
(list "a" "b" "c")
(cons "a" (cons "b" (cons "c" empty)))

(append (list "a" "b") (list "c"))

(list (list "a" "b") (list "c"))
(cons "a" (cons "b" (cons (list "c") empty)))

(define L1 (list 2 3))
(define L2 (list 4))

(cons 1 L1)