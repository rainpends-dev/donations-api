(ns donations.core-test
  (:require [clojure.test :refer [deftest is]]
            [donations.core :refer [total-paid]]))

(deftest total-paid-test
  (is (= 800 (total-paid [{:amount 500 :status :paid}
                          {:amount 300 :status :paid}
                          {:amount 100 :status :pending}])))
  (is (= 0 (total-paid []))))
