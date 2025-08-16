module thirteen {
	requires javafx.controls;
	requires javafx.fxml;
	requires javafx.swing;
	requires javafx.graphics;
	requires java.desktop;
	
	exports menu;
	opens menu to javafx.fxml, javafx.graphics;
	opens art to javafx.graphics, javafx.fxml;
	opens card to javafx.graphics, javafx.fxml;
	opens deck to javafx.graphics, javafx.fxml;
	opens game to javafx.graphics, javafx.fxml;
	opens gameApp to javafx.graphics, javafx.fxml;
	opens hand to javafx.graphics, javafx.fxml;
	opens player to javafx.graphics, javafx.fxml;
}
