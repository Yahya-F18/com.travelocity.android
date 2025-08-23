package eh0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eh0.AbstractC24753d;
import ig0.InterfaceC34215c;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RumEventMetaSerializer.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Leh0/f;", "Lig0/c;", "Leh0/d;", "<init>", "()V", "model", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Leh0/d;)Ljava/lang/String;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: eh0.f */
/* loaded from: classes17.dex */
public final class C24755f implements InterfaceC34215c<AbstractC24753d> {
    @Override // ig0.InterfaceC34215c
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String serialize(@NotNull AbstractC24753d model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!(model instanceof AbstractC24753d.View)) {
            throw new NoWhenBranchMatchedException();
        }
        String string = model.mo73444b().toString();
        Intrinsics.checkNotNullExpressionValue(string, "model.toJson().toString()");
        return string;
    }
}
