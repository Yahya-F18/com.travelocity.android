package u72;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentitySocialAuthButton;

/* compiled from: ThirdPartySignInButtonMode.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lu72/j;", "", "<init>", "()V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lu72/j$a;", "Lu72/j$b;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u72.j */
/* loaded from: classes19.dex */
public abstract class AbstractC74923j {

    /* compiled from: ThirdPartySignInButtonMode.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lu72/j$a;", "Lu72/j;", "", PillElement.JSON_PROPERTY_LABEL, "Ldw/i4$b;", "mark", "<init>", "(Ljava/lang/String;Ldw/i4$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldw/i4$b;", "getMark", "()Ldw/i4$b;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u72.j$a, reason: from toString */
    public static final /* data */ class LOADED extends AbstractC74923j {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final IdentitySocialAuthButton.Mark mark;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LOADED(@NotNull String label, IdentitySocialAuthButton.Mark mark) {
            super(null);
            Intrinsics.checkNotNullParameter(label, "label");
            this.label = label;
            this.mark = mark;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LOADED)) {
                return false;
            }
            LOADED loaded = (LOADED) other;
            return Intrinsics.m123810e(this.label, loaded.label) && Intrinsics.m123810e(this.mark, loaded.mark);
        }

        public int hashCode() {
            int iHashCode = this.label.hashCode() * 31;
            IdentitySocialAuthButton.Mark mark = this.mark;
            return iHashCode + (mark == null ? 0 : mark.hashCode());
        }

        @NotNull
        public String toString() {
            return "LOADED(label=" + this.label + ", mark=" + this.mark + ")";
        }
    }

    /* compiled from: ThirdPartySignInButtonMode.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lu72/j$b;", "Lu72/j;", "<init>", "()V", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u72.j$b */
    public static final class b extends AbstractC74923j {

        /* renamed from: a */
        @NotNull
        public static final b f302934a = new b();

        public b() {
            super(null);
        }
    }

    public /* synthetic */ AbstractC74923j(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC74923j() {
    }
}
