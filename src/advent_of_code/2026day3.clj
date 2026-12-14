(ns advent-of-code.2026day3
  (:require
    [clojure.java.io :as io]
    [clojure.string :as cstr]))

(defn- is-square?
  [grid row col n]
  (and (= "#" (get-in grid [(+ n row) (+ n col)]))
       (= "#" (get-in grid [(+ n row) col]))
       (= "#" (get-in grid [row (+ n col)]))))

(defn- count-squares
  [grid row col]
  (let [l (count grid)]
    (loop [n 1
           total 0]
      (if (or (<= l (+ n row))
              (<= l (+ n col)))
        total
        (if (is-square? grid row col n)
          (recur (inc n) (inc total))
          (recur (inc n) total))))))

(defn part-1
  []
  (let [grid (-> (slurp (io/resource "2026_day3_input.txt"))
                 (cstr/split #"\n")
                 (->> (mapv #(cstr/split % #""))))
        l (count grid)]
    (loop [row 0
           col 0
           total 0]
      (cond
        (= l row) total

        (= l col) (recur (inc row) 0 total)

        (= "#" (-> grid
                   (nth row)
                   (nth col)))
        (recur row
               (inc col)
               (+ total (count-squares grid row col)))

        :else (recur row (inc col) total)))))