package uc3;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSListContent.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0001B\u001f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Luc3/h;", "", "", ListElement.JSON_PROPERTY_INDENT, "Lkotlin/Function0;", "", "view", "<init>", "(ZLkotlin/jvm/functions/Function2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "getIndent", "()Z", "b", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: uc3.h, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSListItemView implements InterfaceC75450b {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean indent;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function2<InterfaceC3048a, Integer, Unit> view;

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSListItemView(boolean z14, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.indent = z14;
        this.view = view;
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m236620a() {
        return this.view;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSListItemView)) {
            return false;
        }
        EGDSListItemView eGDSListItemView = (EGDSListItemView) other;
        return this.indent == eGDSListItemView.indent && Intrinsics.m123810e(this.view, eGDSListItemView.view);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.indent) * 31) + this.view.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSListItemView(indent=" + this.indent + ", view=" + this.view + ")";
    }

    public /* synthetic */ EGDSListItemView(boolean z14, Function2 function2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, function2);
    }
}
