package ld3;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSGridItem.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\fR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lld3/a;", "Lld3/b;", "", "span", "", "id", "Lkotlin/Function0;", "", "content", "<init>", "(ILjava/lang/String;Lkotlin/jvm/functions/Function2;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "d", "b", "Ljava/lang/String;", "getId", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function2;", "getContent", "()Lkotlin/jvm/functions/Function2;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ld3.a, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSGridColumn implements InterfaceC43633b {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int span;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String id;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function2<InterfaceC3048a, Integer, Unit> content;

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSGridColumn(int i14, String str, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.span = i14;
        this.id = str;
        this.content = content;
    }

    @Override // ld3.InterfaceC43633b
    /* renamed from: d, reason: from getter */
    public int getSpan() {
        return this.span;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSGridColumn)) {
            return false;
        }
        EGDSGridColumn eGDSGridColumn = (EGDSGridColumn) other;
        return this.span == eGDSGridColumn.span && Intrinsics.m123810e(this.id, eGDSGridColumn.id) && Intrinsics.m123810e(this.content, eGDSGridColumn.content);
    }

    @Override // ld3.InterfaceC43633b
    @NotNull
    public Function2<InterfaceC3048a, Integer, Unit> getContent() {
        return this.content;
    }

    @Override // ld3.InterfaceC43633b
    public String getId() {
        return this.id;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.span) * 31;
        String str = this.id;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.content.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSGridColumn(span=" + this.span + ", id=" + this.id + ", content=" + this.content + ")";
    }

    public /* synthetic */ EGDSGridColumn(int i14, String str, Function2 function2, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 0 : i14, (i15 & 2) != 0 ? null : str, function2);
    }
}
