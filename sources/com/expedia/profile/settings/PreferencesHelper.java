package com.expedia.profile.settings;

import ad3.EGDSRadioButtonAttributes;
import aw3.InterfaceC5625s0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import md0.ox4;
import org.jetbrains.annotations.NotNull;

/* compiled from: PreferencesHelper.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0004R&\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b0\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/profile/settings/PreferencesHelper;", "", "", "onConfigChange", "()V", "", "selected", "themeSelection", "(I)V", "themeChanged", "Law3/s0;", "", "Lmd0/ox4;", "", "getMapState", "()Law3/s0;", "mapState", "", "Lad3/a;", "getThemeAttributes", "()Ljava/util/List;", "themeAttributes", "getSelected", "()I", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PreferencesHelper {
    @NotNull
    InterfaceC5625s0<Map<ox4, String>> getMapState();

    int getSelected();

    @NotNull
    List<EGDSRadioButtonAttributes> getThemeAttributes();

    void onConfigChange();

    void themeChanged();

    void themeSelection(int selected);
}
