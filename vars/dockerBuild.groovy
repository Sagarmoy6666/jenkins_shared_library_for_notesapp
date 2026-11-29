def call(String image, String tag) {
	echo "[devops-lib] Building image ${image}:${tag}"
	sh "docker build -t ${image}:${tag} ."
}
