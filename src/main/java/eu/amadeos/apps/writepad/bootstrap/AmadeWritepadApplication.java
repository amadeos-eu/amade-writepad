package eu.amadeos.apps.writepad.bootstrap;

import eu.amadeos.commons.app.AmadeApplication;
import eu.amadeos.commons.app.AppInfo;
import eu.amadeos.apps.writepad.ui.main.MainPresenter;
import eu.amadeos.apps.writepad.ui.main.MainWindow;

import java.util.List;

public final class AmadeWritepadApplication {
    public static final AppInfo APP = new AppInfo("amade-writepad", "Writepad", "writepad");

    private AmadeWritepadApplication() {
    }

    /** Opens the file named as first argument; {@code --sample} shows a few pages of sample text instead. */
    public static void main(String[] args) {
        AmadeApplication.launchSingle(APP, args, injector -> {
            MainWindow window = injector.getInstance(MainWindow.class);
            MainPresenter presenter = injector.getInstance(MainPresenter.class);
            window.bind(presenter);
            window.setVisible(true);
            presenter.start(List.of(args));
        }, new WritepadModule());
    }
}
