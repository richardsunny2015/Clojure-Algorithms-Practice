(ns advent-of-code.2026day2
  (:require [clojure.java.io :as io]))

(defonce positions ["r" "o" "y" "g" "b" "v"])

(defn read-to-string
  [reader]
  (let [c (.read reader)]
    (when-not (= -1 c)
      (-> c
          (char)
          (.toString)))))

(defn part-1
  []
  (with-open [r (io/reader (io/resource "2026_day2_input.txt"))]
    (loop [distance 0
           curr "r"]
      (if-let [s (read-to-string r)]
        (recur
         (let [diff (- (.indexOf positions s) (.indexOf positions curr))]
           (if (or (zero? diff) (neg-int? diff))
             (+ distance diff 6)
             (+ distance diff)))
         s)
        distance))))