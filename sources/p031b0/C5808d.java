package p031b0;

import androidx.compose.foundation.text.input.internal.C2481n3;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import p724x1.C81433t0;
import p724x1.C81435u0;

/* compiled from: TextFieldCharSequence.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0000\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010!\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0018¢\u0006\u0004\b#\u0010$J\u001a\u0010&\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010%H\u0096\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000bH\u0016¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001d\u0010\u0004\u001a\u00020\u00038\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b0\u00102\u001a\u0004\b3\u00104R%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b,\u00105\u001a\u0004\b*\u00106R\u0014\u00107\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010)\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00068"}, m122960d2 = {"Lb0/d;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/t0;", "selection", "composition", "Lkotlin/Pair;", "Lb0/h;", "highlight", "<init>", "(Ljava/lang/CharSequence;JLx1/t0;Lkotlin/Pair;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "b", "(I)C", "startIndex", "endIndex", "subSequence", "(II)Ljava/lang/CharSequence;", "", "toString", "()Ljava/lang/String;", "other", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/CharSequence;)Z", "", "destination", "destinationOffset", "sourceStartIndex", "sourceEndIndex", "", "i", "([CIII)V", "h", "()Z", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "d", "Ljava/lang/CharSequence;", "g", "()Ljava/lang/CharSequence;", "e", "J", PhoneLaunchActivity.TAG, "()J", "Lx1/t0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lx1/t0;", "Lkotlin/Pair;", "()Lkotlin/Pair;", "length", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: b0.d */
/* loaded from: classes.dex */
public final class C5808d implements CharSequence {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final CharSequence text;

    /* renamed from: e, reason: from kotlin metadata */
    public final long selection;

    /* renamed from: f, reason: from kotlin metadata */
    public final C81433t0 composition;

    /* renamed from: g, reason: from kotlin metadata */
    public final Pair<C5812h, C81433t0> highlight;

    public /* synthetic */ C5808d(CharSequence charSequence, long j14, C81433t0 c81433t0, Pair pair, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, j14, c81433t0, pair);
    }

    /* renamed from: a */
    public final boolean m26269a(@NotNull CharSequence other) {
        return C41405k.m130416u(this.text, other);
    }

    /* renamed from: b */
    public char m26270b(int index) {
        return this.text.charAt(index);
    }

    /* renamed from: c, reason: from getter */
    public final C81433t0 getComposition() {
        return this.composition;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i14) {
        return m26270b(i14);
    }

    /* renamed from: d */
    public final Pair<C5812h, C81433t0> m26272d() {
        return this.highlight;
    }

    /* renamed from: e */
    public int m26273e() {
        return this.text.length();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || C5808d.class != other.getClass()) {
            return false;
        }
        C5808d c5808d = (C5808d) other;
        return C81433t0.m257760g(this.selection, c5808d.selection) && Intrinsics.m123810e(this.composition, c5808d.composition) && Intrinsics.m123810e(this.highlight, c5808d.highlight) && m26269a(c5808d.text);
    }

    /* renamed from: f, reason: from getter */
    public final long getSelection() {
        return this.selection;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final CharSequence getText() {
        return this.text;
    }

    /* renamed from: h */
    public final boolean m26276h() {
        return this.highlight == null;
    }

    public int hashCode() {
        int iHashCode = ((this.text.hashCode() * 31) + C81433t0.m257768o(this.selection)) * 31;
        C81433t0 c81433t0 = this.composition;
        int iM257768o = (iHashCode + (c81433t0 != null ? C81433t0.m257768o(c81433t0.getPackedValue()) : 0)) * 31;
        Pair<C5812h, C81433t0> pair = this.highlight;
        return iM257768o + (pair != null ? pair.hashCode() : 0);
    }

    /* renamed from: i */
    public final void m26277i(@NotNull char[] destination, int destinationOffset, int sourceStartIndex, int sourceEndIndex) {
        C2481n3.m9566a(this.text, destination, destinationOffset, sourceStartIndex, sourceEndIndex);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return m26273e();
    }

    @Override // java.lang.CharSequence
    @NotNull
    public CharSequence subSequence(int startIndex, int endIndex) {
        return this.text.subSequence(startIndex, endIndex);
    }

    @Override // java.lang.CharSequence
    @NotNull
    public String toString() {
        return this.text.toString();
    }

    public C5808d(CharSequence charSequence, long j14, C81433t0 c81433t0, Pair<C5812h, C81433t0> pair) {
        this.text = charSequence instanceof C5808d ? ((C5808d) charSequence).text : charSequence;
        this.selection = C81435u0.m257779c(j14, 0, charSequence.length());
        this.composition = c81433t0 != null ? C81433t0.m257755b(C81435u0.m257779c(c81433t0.getPackedValue(), 0, charSequence.length())) : null;
        this.highlight = pair != null ? Pair.m122966d(pair, null, C81433t0.m257755b(C81435u0.m257779c(pair.m122971f().getPackedValue(), 0, charSequence.length())), 1, null) : null;
    }

    public /* synthetic */ C5808d(String str, long j14, C81433t0 c81433t0, Pair pair, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? C81433t0.INSTANCE.m257772a() : j14, (i14 & 4) != 0 ? null : c81433t0, (i14 & 8) != 0 ? null : pair, null);
    }
}
