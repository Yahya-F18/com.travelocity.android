package tf0;

import bf0.InterfaceC6448a;
import cf0.NetworkInfo;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.JsonParseException;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import uf0.InterfaceC75585j;

/* compiled from: NetworkInfoDeserializer.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \t2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Ltf0/b;", "Luf0/j;", "", "Lcf0/d;", "Lbf0/a;", "internalLogger", "<init>", "(Lbf0/a;)V", "model", "b", "(Ljava/lang/String;)Lcf0/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbf0/a;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: tf0.b */
/* loaded from: classes17.dex */
public final class C72509b implements InterfaceC75585j<String, NetworkInfo> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* compiled from: NetworkInfoDeserializer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: tf0.b$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f291088d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.f291088d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "Error while trying to deserialize the NetworkInfo: %s", Arrays.copyOf(new Object[]{this.f291088d}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    public C72509b(@NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.internalLogger = internalLogger;
    }

    @Override // uf0.InterfaceC75585j
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public NetworkInfo mo28426a(@NotNull String model) {
        Intrinsics.checkNotNullParameter(model, "model");
        try {
            return NetworkInfo.INSTANCE.m33371a(model);
        } catch (JsonParseException e14) {
            InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), new b(model), e14, false, null, 48, null);
            return null;
        }
    }
}
