package p724x1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p396l2.C42753b;

/* compiled from: TextMeasurer.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lx1/g;", "", "Lx1/n0;", "textLayoutInput", "<init>", "(Lx1/n0;)V", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx1/n0;", "getTextLayoutInput", "()Lx1/n0;", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x1.g */
/* loaded from: classes.dex */
public final class C81406g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TextLayoutInput textLayoutInput;

    public C81406g(@NotNull TextLayoutInput textLayoutInput) {
        this.textLayoutInput = textLayoutInput;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C81406g)) {
            return false;
        }
        TextLayoutInput textLayoutInput = this.textLayoutInput;
        C81406g c81406g = (C81406g) other;
        return Intrinsics.m123810e(textLayoutInput.getText(), c81406g.textLayoutInput.getText()) && textLayoutInput.getStyle().m257804H(c81406g.textLayoutInput.getStyle()) && Intrinsics.m123810e(textLayoutInput.m257681g(), c81406g.textLayoutInput.m257681g()) && textLayoutInput.getMaxLines() == c81406g.textLayoutInput.getMaxLines() && textLayoutInput.getSoftWrap() == c81406g.textLayoutInput.getSoftWrap() && C33529t.m99599g(textLayoutInput.getOverflow(), c81406g.textLayoutInput.getOverflow()) && Intrinsics.m123810e(textLayoutInput.getDensity(), c81406g.textLayoutInput.getDensity()) && textLayoutInput.getLayoutDirection() == c81406g.textLayoutInput.getLayoutDirection() && textLayoutInput.getFontFamilyResolver() == c81406g.textLayoutInput.getFontFamilyResolver() && C42753b.m134727l(textLayoutInput.getConstraints()) == C42753b.m134727l(c81406g.textLayoutInput.getConstraints()) && C42753b.m134726k(textLayoutInput.getConstraints()) == C42753b.m134726k(c81406g.textLayoutInput.getConstraints());
    }

    public int hashCode() {
        TextLayoutInput textLayoutInput = this.textLayoutInput;
        return (((((((((((((((((((textLayoutInput.getText().hashCode() * 31) + textLayoutInput.getStyle().m257805I()) * 31) + textLayoutInput.m257681g().hashCode()) * 31) + textLayoutInput.getMaxLines()) * 31) + Boolean.hashCode(textLayoutInput.getSoftWrap())) * 31) + C33529t.m99600h(textLayoutInput.getOverflow())) * 31) + textLayoutInput.getDensity().hashCode()) * 31) + textLayoutInput.getLayoutDirection().hashCode()) * 31) + textLayoutInput.getFontFamilyResolver().hashCode()) * 31) + Integer.hashCode(C42753b.m134727l(textLayoutInput.getConstraints()))) * 31) + Integer.hashCode(C42753b.m134726k(textLayoutInput.getConstraints()));
    }
}
