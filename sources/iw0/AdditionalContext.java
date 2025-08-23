package iw0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: AdditionalContext.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0013B%\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Liw0/a;", "", "Liw0/g;", "userInterface", "", "Liw0/b;", "algorithmList", "<init>", "(Liw0/g;[Liw0/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Liw0/g;", "getUserInterface", "()Liw0/g;", "setUserInterface", "(Liw0/g;)V", "b", "[Liw0/b;", "getAlgorithmList", "()[Liw0/b;", "setAlgorithmList", "([Liw0/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iw0.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class AdditionalContext {

    /* renamed from: d */
    public static final int f136577d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("user_interface")
    public UserInterface userInterface;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("algorithm_list")
    public AlgorithmListItem[] algorithmList;

    /* JADX WARN: Multi-variable type inference failed */
    public AdditionalContext() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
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
        UserInterface userInterface = this.userInterface;
        int iHashCode = (userInterface == null ? 0 : userInterface.hashCode()) * 31;
        AlgorithmListItem[] algorithmListItemArr = this.algorithmList;
        return iHashCode + (algorithmListItemArr != null ? Arrays.hashCode(algorithmListItemArr) : 0);
    }

    @NotNull
    public String toString() {
        return "AdditionalContext(userInterface=" + this.userInterface + ", algorithmList=" + Arrays.toString(this.algorithmList) + ")";
    }

    public AdditionalContext(UserInterface userInterface, AlgorithmListItem[] algorithmListItemArr) {
        this.userInterface = userInterface;
        this.algorithmList = algorithmListItemArr;
    }

    public /* synthetic */ AdditionalContext(UserInterface userInterface, AlgorithmListItem[] algorithmListItemArr, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : userInterface, (i14 & 2) != 0 ? null : algorithmListItemArr);
    }
}
