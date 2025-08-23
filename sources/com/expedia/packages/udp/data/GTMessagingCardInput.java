package com.expedia.packages.udp.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.PackageUIMessagingCardInputsInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: GTMessagingCardInput.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/packages/udp/data/GTMessagingCardInput;", "", "Lmd0/cl2;", "packageGTMessagingCardInput", "<init>", "(Lmd0/cl2;)V", "component1", "()Lmd0/cl2;", "copy", "(Lmd0/cl2;)Lcom/expedia/packages/udp/data/GTMessagingCardInput;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/cl2;", "getPackageGTMessagingCardInput", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class GTMessagingCardInput {
    public static final int $stable = 8;
    private final PackageUIMessagingCardInputsInput packageGTMessagingCardInput;

    /* JADX WARN: Multi-variable type inference failed */
    public GTMessagingCardInput() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ GTMessagingCardInput copy$default(GTMessagingCardInput gTMessagingCardInput, PackageUIMessagingCardInputsInput packageUIMessagingCardInputsInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            packageUIMessagingCardInputsInput = gTMessagingCardInput.packageGTMessagingCardInput;
        }
        return gTMessagingCardInput.copy(packageUIMessagingCardInputsInput);
    }

    /* renamed from: component1, reason: from getter */
    public final PackageUIMessagingCardInputsInput getPackageGTMessagingCardInput() {
        return this.packageGTMessagingCardInput;
    }

    @NotNull
    public final GTMessagingCardInput copy(PackageUIMessagingCardInputsInput packageGTMessagingCardInput) {
        return new GTMessagingCardInput(packageGTMessagingCardInput);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GTMessagingCardInput) && Intrinsics.m123810e(this.packageGTMessagingCardInput, ((GTMessagingCardInput) other).packageGTMessagingCardInput);
    }

    public final PackageUIMessagingCardInputsInput getPackageGTMessagingCardInput() {
        return this.packageGTMessagingCardInput;
    }

    public int hashCode() {
        PackageUIMessagingCardInputsInput packageUIMessagingCardInputsInput = this.packageGTMessagingCardInput;
        if (packageUIMessagingCardInputsInput == null) {
            return 0;
        }
        return packageUIMessagingCardInputsInput.hashCode();
    }

    @NotNull
    public String toString() {
        return "GTMessagingCardInput(packageGTMessagingCardInput=" + this.packageGTMessagingCardInput + ")";
    }

    public GTMessagingCardInput(PackageUIMessagingCardInputsInput packageUIMessagingCardInputsInput) {
        this.packageGTMessagingCardInput = packageUIMessagingCardInputsInput;
    }

    public /* synthetic */ GTMessagingCardInput(PackageUIMessagingCardInputsInput packageUIMessagingCardInputsInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : packageUIMessagingCardInputsInput);
    }
}
