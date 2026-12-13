;; The first three lines of this file were inserted by DrRacket. They record metadata
;; about the language level of this file in a form that our tools can easily process.
#reader(lib "htdp-beginner-reader.ss" "lang")((modname larger-image) (read-case-sensitive #t) (teachpacks ()) (htdp-settings #(#t constructor repeating-decimal #f #t none #f () #f)))
;; Problem:
;; Design a function that consumes two images and produces true if the first is larger than the second.

(require 2htdp/image)

;; Image, Image -> Boolean
;; Produce true if img1 width and length greater than img2 width and length.

(check-expect (greater-img? (rectangle 20 30 "solid" "red")
                            (rectangle 10 20 "solid" "blue"))
              (and (> (image-width (rectangle 20 30 "solid" "red"))
                      (image-width (rectangle 10 20 "solid" "blue")))
                   (> (image-height (rectangle 20 30 "solid" "red"))
                      (image-height (rectangle 10 20 "solid" "red")))))

;(check-expect (greater-img? (rectangle 20 30 "solid" "red")
;                            (rectangle 10 20 "solid" "blue")) true)
;(check-expect (greater-img? (rectangle 20 30 "solid" "red")
;                            (rectangle 30 40 "solid" "blue")) false)
;(check-expect (greater-img? (rectangle 20 30 "solid" "red")
;                            (rectangle 20 30 "solid" "blue")) false)
;(check-expect (greater-img? (rectangle 20 30 "solid" "red")
;                            (rectangle 10 30 "solid" "blue")) false)
;(check-expect (greater-img? (rectangle 20 30 "solid" "red")
;                            (rectangle 30 30 "solid" "blue")) false)
;(check-expect (greater-img? (rectangle 20 30 "solid" "red")
;                            (rectangle 20 20 "solid" "blue")) false)
;(check-expect (greater-img? (rectangle 20 30 "solid" "red")
;                            (rectangle 20 40 "solid" "blue")) false)
;(check-expect (greater-img? (rectangle 20 30 "solid" "red")
;                            (rectangle 10 20 "solid" "blue")) false)
;(check-expect (greater-img? (rectangle 20 30 "solid" "red")
;                            (rectangle 10 20 "solid" "blue")) false)

;(define (greater-img? img1 img2) true)

;(define (greater-img? img1 img2)
;  (... img1 img2))

(define (greater-img? img1 img2)
  (and (> (image-width img1)
           (image-width img2))
        (> (image-height img1)
           (image-height img2))))