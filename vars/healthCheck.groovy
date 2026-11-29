def call(String url, int retries = 10) {
	echo "Running health check"
	sh """
		for i in \$(seq 1 ${retries}); do
                        curl -fs ${url} && exit 0
                        echo "Waiting for app... attempt \$i"; sleep 3
                done
                echo "App did not become healthy"; exit 1
	"""
}
