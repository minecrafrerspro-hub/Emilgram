package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;

import org.telegram.messenger.EmigramConfig;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.HeaderCell;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Cells.TextInfoPrivacyCell;
import org.telegram.ui.Components.LayoutHelper;

public class EmigramSettingsActivity extends BaseFragment {

    @Override
    public View createView(Context context) {
        actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        actionBar.setTitle(LocaleController.getString(R.string.EmigramSettings));
        actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {
            @Override
            public void onItemClick(int id) {
                if (id == -1) {
                    finishFragment();
                }
            }
        });

        FrameLayout frame = new FrameLayout(context);
        frame.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundGray));
        ScrollView scroll = new ScrollView(context);
        LinearLayout list = new LinearLayout(context);
        list.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(list, new ScrollView.LayoutParams(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
        frame.addView(scroll, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.MATCH_PARENT));

        header(context, list, R.string.EmigramGhost);
        check(context, list, R.string.EmigramHideRead, EmigramConfig.HIDE_READ);
        check(context, list, R.string.EmigramHideTyping, EmigramConfig.HIDE_TYPING);
        check(context, list, R.string.EmigramHideOnline, EmigramConfig.HIDE_ONLINE);
        info(context, list, R.string.EmigramGhostInfo);

        header(context, list, R.string.EmigramChats);
        check(context, list, R.string.EmigramConfirmCalls, EmigramConfig.CONFIRM_CALLS);
        check(context, list, R.string.EmigramConfirmStickers, EmigramConfig.CONFIRM_STICKERS);
        check(context, list, R.string.EmigramSeconds, EmigramConfig.SECONDS);

        header(context, list, R.string.EmigramDesign);
        check(context, list, R.string.EmigramTransparent, EmigramConfig.TRANSPARENT);
        info(context, list, R.string.EmigramRestartInfo);

        return fragmentView = frame;
    }

    private void header(Context context, LinearLayout list, int text) {
        HeaderCell cell = new HeaderCell(context);
        cell.setText(LocaleController.getString(text));
        cell.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
        list.addView(cell, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
    }

    private void check(Context context, LinearLayout list, int text, String key) {
        TextCheckCell cell = new TextCheckCell(context);
        cell.setTextAndCheck(LocaleController.getString(text), EmigramConfig.get(key), true);
        cell.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
        cell.setOnClickListener(v -> {
            boolean value = !EmigramConfig.get(key);
            EmigramConfig.set(key, value);
            cell.setChecked(value);
        });
        list.addView(cell, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
    }

    private void info(Context context, LinearLayout list, int text) {
        TextInfoPrivacyCell cell = new TextInfoPrivacyCell(context);
        cell.setText(LocaleController.getString(text));
        list.addView(cell, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
    }
}
