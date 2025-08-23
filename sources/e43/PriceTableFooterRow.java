package e43;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.InterfaceC7539e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceTableRow.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le43/s;", "Le43/l0;", "Lc53/e0;", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/CharSequence;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/CharSequence;", "getText", "()Ljava/lang/CharSequence;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e43.s, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class PriceTableFooterRow extends AbstractC23967l0 implements InterfaceC7539e0 {

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final CharSequence text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriceTableFooterRow(@NotNull CharSequence text) {
        super(EnumC23973o0.f84210j, null);
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PriceTableFooterRow) && Intrinsics.m123810e(this.text, ((PriceTableFooterRow) other).text);
    }

    @Override // kotlin.InterfaceC7539e0
    @NotNull
    public CharSequence getText() {
        return this.text;
    }

    public int hashCode() {
        return this.text.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceTableFooterRow(text=" + ((Object) this.text) + ")";
    }
}
