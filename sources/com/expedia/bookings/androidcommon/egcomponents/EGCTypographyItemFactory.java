package com.expedia.bookings.androidcommon.egcomponents;

import b53.EnumC6044a;
import com.expedia.bookings.data.DrawableResource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.Signal;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGCTypographyItemFactory.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J[\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lb53/a;", "style", "", "contentDescription", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", IconElement.JSON_PROPERTY_ICON, "", "listPosition", "Lc53/x;", "signal", "tag", "Lj23/d$l1;", "create", "(Ljava/lang/CharSequence;Lb53/a;Ljava/lang/String;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Ljava/lang/Integer;Lc53/x;Ljava/lang/String;)Lj23/d$l1;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface EGCTypographyItemFactory {

    /* compiled from: EGCTypographyItemFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ AbstractC36062d.Typography create$default(EGCTypographyItemFactory eGCTypographyItemFactory, CharSequence charSequence, EnumC6044a enumC6044a, String str, DrawableResource.ResIdHolder resIdHolder, Integer num, Signal signal, String str2, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: create");
            }
            if ((i14 & 4) != 0) {
                str = null;
            }
            if ((i14 & 8) != 0) {
                resIdHolder = null;
            }
            if ((i14 & 16) != 0) {
                num = null;
            }
            if ((i14 & 32) != 0) {
                signal = null;
            }
            if ((i14 & 64) != 0) {
                str2 = null;
            }
            return eGCTypographyItemFactory.create(charSequence, enumC6044a, str, resIdHolder, num, signal, str2);
        }
    }

    @NotNull
    AbstractC36062d.Typography create(@NotNull CharSequence text, @NotNull EnumC6044a style, String contentDescription, DrawableResource.ResIdHolder icon, Integer listPosition, Signal signal, String tag);
}
