package com.expedia.bookings.androidcommon.egcomponents;

import b53.EnumC6044a;
import com.expedia.bookings.data.DrawableResource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.Signal;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGCTypographyItemFactory.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003JQ\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactoryImpl;", "Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;", "<init>", "()V", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lb53/a;", "style", "", "contentDescription", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", IconElement.JSON_PROPERTY_ICON, "", "listPosition", "Lc53/x;", "signal", "tag", "Lj23/d$l1;", "create", "(Ljava/lang/CharSequence;Lb53/a;Ljava/lang/String;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Ljava/lang/Integer;Lc53/x;Ljava/lang/String;)Lj23/d$l1;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class EGCTypographyItemFactoryImpl implements EGCTypographyItemFactory {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory
    @NotNull
    public AbstractC36062d.Typography create(@NotNull CharSequence text, @NotNull EnumC6044a style, String contentDescription, DrawableResource.ResIdHolder icon, Integer listPosition, Signal signal, String tag) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(style, "style");
        return new AbstractC36062d.Typography(new TypographyViewModel(style, text, icon, listPosition, contentDescription, signal, tag, null, 128, null));
    }
}
