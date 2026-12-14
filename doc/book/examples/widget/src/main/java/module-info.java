module org.example.widget {

	requires transitive org.example.library;
	requires transitive org.nasdanika.sdk.runtime.widget;
	// HTML and Bootstrap as formats; the view does not use them, a test renders it with them
	requires org.nasdanika.sdk.runtime.models.html.bootstrap.widgets;

	exports org.example.widget;

}
