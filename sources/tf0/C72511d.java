package tf0;

import cf0.NetworkInfo;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ig0.InterfaceC34215c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NetworkInfoSerializer.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ltf0/d;", "Lig0/c;", "Lcf0/d;", "<init>", "()V", "model", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcf0/d;)Ljava/lang/String;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: tf0.d */
/* loaded from: classes17.dex */
public final class C72511d implements InterfaceC34215c<NetworkInfo> {
    @Override // ig0.InterfaceC34215c
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String serialize(@NotNull NetworkInfo model) {
        Intrinsics.checkNotNullParameter(model, "model");
        String string = model.m33370h().m53956k().toString();
        Intrinsics.checkNotNullExpressionValue(string, "model.toJson().asJsonObject.toString()");
        return string;
    }
}
