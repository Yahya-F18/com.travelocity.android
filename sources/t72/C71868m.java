package t72;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import md0.GraphQLPairInput;
import md0.IdentityAccountTakeOverInput;
import md0.zh1;
import org.jetbrains.annotations.NotNull;

/* compiled from: AtoProcessor.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/zh1;", "type", "", "", "inputKeys", "value", "Lmd0/yh1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/zh1;Ljava/util/List;Ljava/lang/String;)Lmd0/yh1;", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t72.m */
/* loaded from: classes19.dex */
public final class C71868m {
    /* renamed from: a */
    public static final IdentityAccountTakeOverInput m224284a(@NotNull zh1 type, @NotNull List<String> inputKeys, @NotNull String value) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(inputKeys, "inputKeys");
        Intrinsics.checkNotNullParameter(value, "value");
        if (inputKeys.isEmpty()) {
            return null;
        }
        return new IdentityAccountTakeOverInput(C41063f.m123533t(new GraphQLPairInput(inputKeys.get(0), value)), type.toString());
    }
}
