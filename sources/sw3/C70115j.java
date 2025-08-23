package sw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: JsonElementBuilders.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a4\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u000b\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lsw3/e0;", "", Element.JSON_PROPERTY_KEY, "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "Lsw3/i;", "b", "(Lsw3/e0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lsw3/i;", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsw3/e0;Ljava/lang/String;Ljava/lang/String;)Lsw3/i;", "kotlinx-serialization-json"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sw3.j */
/* loaded from: classes11.dex */
public final class C70115j {
    /* renamed from: a */
    public static final AbstractC70113i m218795a(@NotNull C70106e0 c70106e0, @NotNull String key, String str) {
        Intrinsics.checkNotNullParameter(c70106e0, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return c70106e0.m218770b(key, C70116k.m218799c(str));
    }

    /* renamed from: b */
    public static final AbstractC70113i m218796b(@NotNull C70106e0 c70106e0, @NotNull String key, @NotNull Function1<? super C70106e0, Unit> builderAction) {
        Intrinsics.checkNotNullParameter(c70106e0, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        C70106e0 c70106e02 = new C70106e0();
        builderAction.invoke(c70106e02);
        return c70106e0.m218770b(key, c70106e02.m218769a());
    }
}
