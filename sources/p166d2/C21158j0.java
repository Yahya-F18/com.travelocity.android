package p166d2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import p724x1.C81400d;

/* compiled from: VisualTransformation.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ld2/j0;", "Ld2/b1;", "", "mask", "<init>", "(C)V", "Lx1/d;", TextNodeElement.JSON_PROPERTY_TEXT, "Ld2/z0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/d;)Ld2/z0;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "b", "C", "getMask", "()C", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: d2.j0 */
/* loaded from: classes.dex */
public final class C21158j0 implements InterfaceC21142b1 {

    /* renamed from: b, reason: from kotlin metadata */
    public final char mask;

    public C21158j0() {
        this((char) 0, 1, null);
    }

    @Override // p166d2.InterfaceC21142b1
    @NotNull
    /* renamed from: a */
    public TransformedText mo28191a(@NotNull C81400d text) {
        return new TransformedText(new C81400d(C41405k.m130403F(String.valueOf(this.mask), text.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String().length()), null, null, 6, null), InterfaceC21154h0.INSTANCE.m62075a());
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof C21158j0) && this.mask == ((C21158j0) other).mask;
    }

    public int hashCode() {
        return Character.hashCode(this.mask);
    }

    public C21158j0(char c14) {
        this.mask = c14;
    }

    public /* synthetic */ C21158j0(char c14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? (char) 8226 : c14);
    }
}
