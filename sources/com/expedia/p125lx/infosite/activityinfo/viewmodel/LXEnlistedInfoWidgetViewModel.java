package com.expedia.p125lx.infosite.activityinfo.viewmodel;

import com.expedia.p125lx.infosite.activityinfo.Content;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: LXEnlistedInfoWidgetViewModel.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R%\u0010\u000b\u001a\u0010\u0012\f\u0012\n \n*\u0004\u0018\u00010\t0\t0\b8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/lx/infosite/activityinfo/viewmodel/LXEnlistedInfoWidgetViewModel;", "", "<init>", "()V", "", TextNodeElement.JSON_PROPERTY_TEXT, "removeParagraphTags", "(Ljava/lang/String;)Ljava/lang/String;", "Lvt3/b;", "Lcom/expedia/lx/infosite/activityinfo/Content$EnlistedInfo;", "kotlin.jvm.PlatformType", "infoStream", "Lvt3/b;", "getInfoStream", "()Lvt3/b;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXEnlistedInfoWidgetViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Content.EnlistedInfo> infoStream;

    public LXEnlistedInfoWidgetViewModel() {
        C78332b<Content.EnlistedInfo> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.infoStream = c78332bM246056c;
    }

    @NotNull
    public final C78332b<Content.EnlistedInfo> getInfoStream() {
        return this.infoStream;
    }

    @NotNull
    public final String removeParagraphTags(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return C41405k.m130405H(C41405k.m130405H(text, "<p>", "", true), "</p>", "", true);
    }
}
