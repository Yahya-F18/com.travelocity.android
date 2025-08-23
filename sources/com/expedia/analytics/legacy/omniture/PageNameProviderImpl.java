package com.expedia.analytics.legacy.omniture;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PageNameProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \n2\u00020\u00012\u00020\u0002:\u0001\nB\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/analytics/legacy/omniture/PageNameProviderImpl;", "Lcom/expedia/analytics/legacy/omniture/PageNameProvider;", "Lcom/expedia/analytics/legacy/omniture/PageNameSetter;", "<init>", "()V", "setCurrentPageName", "", "pageName", "", "getCurrentPageName", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PageNameProviderImpl implements PageNameProvider, PageNameSetter {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static String currentPageName = "";

    /* compiled from: PageNameProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/analytics/legacy/omniture/PageNameProviderImpl$Companion;", "", "<init>", "()V", "currentPageName", "", "getCurrentPageName", "()Ljava/lang/String;", "setCurrentPageName", "(Ljava/lang/String;)V", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getCurrentPageName() {
            return PageNameProviderImpl.currentPageName;
        }

        public final void setCurrentPageName(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            PageNameProviderImpl.currentPageName = str;
        }

        private Companion() {
        }
    }

    @Override // com.expedia.analytics.legacy.omniture.PageNameProvider
    @NotNull
    public String getCurrentPageName() {
        return currentPageName;
    }

    @Override // com.expedia.analytics.legacy.omniture.PageNameSetter
    public void setCurrentPageName(@NotNull String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        currentPageName = pageName;
    }
}
