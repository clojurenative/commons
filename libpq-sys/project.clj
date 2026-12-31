(defproject org.jank-lang.commons/libpq-sys "0.1-SNAPSHOT"
  :description "Raw package for libpq."
  :url "https://github.com/jank-lang/commons"
  :license {:name "The PostgreSQL License"
            :url "https://www.postgresql.org/about/licence/"}
  :plugins [[org.jank-lang/lein-jank "2026.10-1"]]
  :middleware [leiningen.jank/middleware]
  :build-dependencies [[org.jank-lang.commons/jank-build "2026.10-1"]])
