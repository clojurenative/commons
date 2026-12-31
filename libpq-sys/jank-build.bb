(require '[jank.build.pkg-config :refer [pkg-config]]
         '[jank.build.util :refer [link-dir]]
         '[babashka.process :as process])

(pkg-config *input* "libpq")

(let [pkglibdir (-> {:out :string}
                    (process/shell "pg_config" "--pkglibdir")
                    :out)]
  (link-dir pkglibdir))
