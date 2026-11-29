def call(Map cfg) {
	echo "Deploying image for application"

	def titleArg = cfg.title ? '-e APP_TITLE="$APP_TITLE"' : ''

	withEnv(["APP_TITLE=${cfg.title ?: ''}"]) {
		sh """
			
			docker rm -f ${cfg.name} || true
			docker run -d --name ${cfg.name} --restart unless-stopped \
                        -p ${cfg.port}:5000 -v ${cfg.volume}:/app/data \
			${titleArg} \
                        ${cfg.image}:${cfg.tag}
		"""
	}

}
