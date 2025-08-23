package uc3;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSListContent.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Luc3/e;", "", "", ListElement.JSON_PROPERTY_INDENT, "Lkotlin/Function1;", "", "", "content", "<init>", "(ZLkotlin/jvm/functions/Function3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", "Lkotlin/jvm/functions/Function3;", "()Lkotlin/jvm/functions/Function3;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: uc3.e, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSListItemComposable implements InterfaceC75450b {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean indent;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function3<Float, InterfaceC3048a, Integer, Unit> content;

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSListItemComposable(boolean z14, @NotNull Function3<? super Float, ? super InterfaceC3048a, ? super Integer, Unit> content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.indent = z14;
        this.content = content;
    }

    @NotNull
    /* renamed from: a */
    public final Function3<Float, InterfaceC3048a, Integer, Unit> m236615a() {
        return this.content;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIndent() {
        return this.indent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSListItemComposable)) {
            return false;
        }
        EGDSListItemComposable eGDSListItemComposable = (EGDSListItemComposable) other;
        return this.indent == eGDSListItemComposable.indent && Intrinsics.m123810e(this.content, eGDSListItemComposable.content);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.indent) * 31) + this.content.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSListItemComposable(indent=" + this.indent + ", content=" + this.content + ")";
    }
}
