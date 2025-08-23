package com.expedia.profile.legal.actionhandler;

import com.expedia.profile.C17494R;
import com.expedia.profile.common.NavEvent;
import com.expedia.profile.webview.WebviewBuilderSource;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: LegalLinksRouteHandler.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/profile/legal/actionhandler/LegalLinksRouteHandler;", "", "webViewBuilderSource", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "<init>", "(Lcom/expedia/profile/webview/WebviewBuilderSource;)V", "getNavEvent", "Lcom/expedia/profile/common/NavEvent;", PlaceTypes.ROUTE, "", "Companion", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LegalLinksRouteHandler {

    @Deprecated
    @NotNull
    public static final String ACKNOWLEDGEMENTS = "/acknowledgement";

    @Deprecated
    @NotNull
    public static final String ATOL_INFO = "/atolinfo";

    @Deprecated
    @NotNull
    public static final String USER_PRIVACY = "/userprivacysetting";

    @NotNull
    private final WebviewBuilderSource webViewBuilderSource;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: LegalLinksRouteHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/profile/legal/actionhandler/LegalLinksRouteHandler$Companion;", "", "<init>", "()V", "ACKNOWLEDGEMENTS", "", "USER_PRIVACY", "ATOL_INFO", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public LegalLinksRouteHandler(@NotNull WebviewBuilderSource webViewBuilderSource) {
        Intrinsics.checkNotNullParameter(webViewBuilderSource, "webViewBuilderSource");
        this.webViewBuilderSource = webViewBuilderSource;
    }

    public final NavEvent getNavEvent(@NotNull String route) {
        Intrinsics.checkNotNullParameter(route, "route");
        if (C41405k.m130413P(route, ACKNOWLEDGEMENTS, false, 2, null)) {
            return new NavEvent.NavById(C17494R.id.openSourceLicenseWebViewActivity, null, null, 6, null);
        }
        if (C41405k.m130413P(route, ATOL_INFO, false, 2, null)) {
            return new NavEvent.NavByIntent(this.webViewBuilderSource.provide(C17494R.string.label_atol_long_message));
        }
        if (!C41405k.m130413P(route, USER_PRIVACY, false, 2, null)) {
            return null;
        }
        return new NavEvent.NavById(C17494R.id.gdprActivity, null, null, 6, null);
    }
}
