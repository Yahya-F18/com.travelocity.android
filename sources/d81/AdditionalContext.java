package d81;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: AdditionalContext.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0013B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Ld81/a;", "", "Ld81/i;", "userInterface", "", "Ld81/b;", "algorithmList", "<init>", "(Ld81/i;[Ld81/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ld81/i;", "getUserInterface", "()Ld81/i;", "setUserInterface", "(Ld81/i;)V", "b", "[Ld81/b;", "getAlgorithmList", "()[Ld81/b;", "setAlgorithmList", "([Ld81/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d81.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class AdditionalContext {

    /* renamed from: d */
    public static final int f73647d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("user_interface")
    @NotNull
    public UserInterface userInterface;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("algorithm_list")
    public C21359b[] algorithmList;

    public AdditionalContext(@NotNull UserInterface userInterface, C21359b[] c21359bArr) {
        Intrinsics.checkNotNullParameter(userInterface, "userInterface");
        this.userInterface = userInterface;
        this.algorithmList = c21359bArr;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdditionalContext)) {
            return false;
        }
        AdditionalContext additionalContext = (AdditionalContext) other;
        return Intrinsics.m123810e(this.userInterface, additionalContext.userInterface) && Intrinsics.m123810e(this.algorithmList, additionalContext.algorithmList);
    }

    public int hashCode() {
        int iHashCode = this.userInterface.hashCode() * 31;
        C21359b[] c21359bArr = this.algorithmList;
        return iHashCode + (c21359bArr == null ? 0 : Arrays.hashCode(c21359bArr));
    }

    @NotNull
    public String toString() {
        return "AdditionalContext(userInterface=" + this.userInterface + ", algorithmList=" + Arrays.toString(this.algorithmList) + ")";
    }

    public /* synthetic */ AdditionalContext(UserInterface userInterface, C21359b[] c21359bArr, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(userInterface, (i14 & 2) != 0 ? null : c21359bArr);
    }
}
