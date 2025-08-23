package p594s3;

import android.content.ComponentName;
import android.os.Bundle;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41081x;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: GetCustomCredentialOption.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001BM\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010BC\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000f\u0010\u0011BM\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ls3/q0;", "Ls3/m;", "Landroid/os/Bundle;", "requestData", "", "type", "candidateQueryData", "", "isSystemProviderRequired", "isAutoSelectAllowed", "", "Landroid/content/ComponentName;", "allowedProviders", "", "typePriorityHint", "<init>", "(Landroid/os/Bundle;Ljava/lang/String;Landroid/os/Bundle;ZZLjava/util/Set;I)V", "(Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;ZZLjava/util/Set;)V", "(Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;ZZLjava/util/Set;I)V", "credentials_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: s3.q0 */
/* loaded from: classes.dex */
public class C67157q0 extends AbstractC67148m {
    public /* synthetic */ C67157q0(Bundle bundle, String str, Bundle bundle2, boolean z14, boolean z15, Set set, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(bundle, str, bundle2, z14, (i15 & 16) != 0 ? false : z15, (Set<ComponentName>) ((i15 & 32) != 0 ? C41081x.m123629e() : set), (i15 & 64) != 0 ? 2000 : i14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C67157q0(@NotNull Bundle requestData, @NotNull String type, @NotNull Bundle candidateQueryData, boolean z14, boolean z15, @NotNull Set<ComponentName> allowedProviders, int i14) {
        super(type, requestData, candidateQueryData, z14, z15, allowedProviders, i14);
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(candidateQueryData, "candidateQueryData");
        Intrinsics.checkNotNullParameter(allowedProviders, "allowedProviders");
        if (type.length() <= 0) {
            throw new IllegalArgumentException("type should not be empty");
        }
        if (i14 == 100) {
            throw new IllegalArgumentException("Custom types should not have passkey level priority.");
        }
    }

    public /* synthetic */ C67157q0(String str, Bundle bundle, Bundle bundle2, boolean z14, boolean z15, Set set, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, bundle, bundle2, z14, (i14 & 16) != 0 ? false : z15, (i14 & 32) != 0 ? C41081x.m123629e() : set);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public C67157q0(@NotNull String type, @NotNull Bundle requestData, @NotNull Bundle candidateQueryData, boolean z14, boolean z15, @NotNull Set<ComponentName> allowedProviders) {
        this(requestData, type, candidateQueryData, z14, z15, allowedProviders, 0, 64, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        Intrinsics.checkNotNullParameter(candidateQueryData, "candidateQueryData");
        Intrinsics.checkNotNullParameter(allowedProviders, "allowedProviders");
    }

    public /* synthetic */ C67157q0(String str, Bundle bundle, Bundle bundle2, boolean z14, boolean z15, Set set, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, bundle, bundle2, z14, (i15 & 16) != 0 ? false : z15, (Set<ComponentName>) ((i15 & 32) != 0 ? C41081x.m123629e() : set), (i15 & 64) != 0 ? 2000 : i14);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C67157q0(@NotNull String type, @NotNull Bundle requestData, @NotNull Bundle candidateQueryData, boolean z14, boolean z15, @NotNull Set<ComponentName> allowedProviders, int i14) {
        this(requestData, type, candidateQueryData, z14, z15, allowedProviders, i14);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        Intrinsics.checkNotNullParameter(candidateQueryData, "candidateQueryData");
        Intrinsics.checkNotNullParameter(allowedProviders, "allowedProviders");
    }
}
