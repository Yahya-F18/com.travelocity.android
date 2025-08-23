package ig0;

import bf0.InterfaceC6448a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* compiled from: Serializer.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\u001a5\u0010\u0007\u001a\u0004\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "T", "Lig0/c;", "model", "Lbf0/a;", "internalLogger", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lig0/c;Ljava/lang/Object;Lbf0/a;)[B", "dd-sdk-android-core_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: ig0.d */
/* loaded from: classes17.dex */
public final class C34216d {

    /* compiled from: Serializer.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "T", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ig0.d$a */
    public static final class a extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ T f130027d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(T t14) {
            super(0);
            this.f130027d = t14;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "Error serializing %s model", Arrays.copyOf(new Object[]{this.f130027d.getClass().getSimpleName()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* renamed from: a */
    public static final <T> byte[] m101937a(@NotNull InterfaceC34215c<T> interfaceC34215c, @NotNull T model, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(interfaceC34215c, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        try {
            String strSerialize = interfaceC34215c.serialize(model);
            if (strSerialize == null) {
                return null;
            }
            byte[] bytes = strSerialize.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return bytes;
        } catch (Throwable th4) {
            InterfaceC6448a.b.m28026b(internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.USER, InterfaceC6448a.d.TELEMETRY), new a(model), th4, false, null, 48, null);
            return null;
        }
    }
}
