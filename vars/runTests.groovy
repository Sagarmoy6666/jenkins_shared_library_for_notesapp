def call(String image, String tag) {
	echo "Running Tests"
	sh """docker run --rm -v "\$WORKSPACE/tests":/app/tests:ro ${image}:${tag} pytest -v -p no:cacheprovider tests/"""
}
