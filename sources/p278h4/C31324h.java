package p278h4;

import androidx.datastore.core.CorruptionException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p199e4.InterfaceC23929j;
import p260g4.C28860d;
import p260g4.C28862f;
import p260g4.C28863g;
import p260g4.C28864h;
import p278h4.AbstractC31320d;

/* compiled from: PreferencesSerializer.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\""}, m122960d2 = {"Lh4/h;", "Le4/j;", "Lh4/d;", "<init>", "()V", "Ljava/io/InputStream;", "input", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/io/InputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t", "Ljava/io/OutputStream;", "output", "", "h", "(Lh4/d;Ljava/io/OutputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "value", "Lg4/h;", "g", "(Ljava/lang/Object;)Lg4/h;", "", "name", "Lh4/a;", "mutablePreferences", "d", "(Ljava/lang/String;Lg4/h;Lh4/a;)V", "b", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "()Ljava/lang/String;", "fileExtension", "e", "()Lh4/d;", "defaultValue", "datastore-preferences-core"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: h4.h */
/* loaded from: classes.dex */
public final class C31324h implements InterfaceC23929j<AbstractC31320d> {

    /* renamed from: a */
    @NotNull
    public static final C31324h f117310a = new C31324h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String fileExtension = "preferences_pb";

    /* compiled from: PreferencesSerializer.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: h4.h$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f117312a;

        static {
            int[] iArr = new int[C28864h.b.values().length];
            iArr[C28864h.b.BOOLEAN.ordinal()] = 1;
            iArr[C28864h.b.FLOAT.ordinal()] = 2;
            iArr[C28864h.b.DOUBLE.ordinal()] = 3;
            iArr[C28864h.b.INTEGER.ordinal()] = 4;
            iArr[C28864h.b.LONG.ordinal()] = 5;
            iArr[C28864h.b.STRING.ordinal()] = 6;
            iArr[C28864h.b.STRING_SET.ordinal()] = 7;
            iArr[C28864h.b.VALUE_NOT_SET.ordinal()] = 8;
            f117312a = iArr;
        }
    }

    @Override // p199e4.InterfaceC23929j
    /* renamed from: c */
    public Object mo70367c(@NotNull InputStream inputStream, @NotNull Continuation<? super AbstractC31320d> continuation) throws IOException {
        C28862f c28862fM85940a = C28860d.INSTANCE.m85940a(inputStream);
        C31317a c31317aM93328b = C31321e.m93328b(new AbstractC31320d.b[0]);
        Map<String, C28864h> mapM85946F = c28862fM85940a.m85946F();
        Intrinsics.checkNotNullExpressionValue(mapM85946F, "preferencesProto.preferencesMap");
        for (Map.Entry<String, C28864h> entry : mapM85946F.entrySet()) {
            String name = entry.getKey();
            C28864h value = entry.getValue();
            C31324h c31324h = f117310a;
            Intrinsics.checkNotNullExpressionValue(name, "name");
            Intrinsics.checkNotNullExpressionValue(value, "value");
            c31324h.m93338d(name, value, c31317aM93328b);
        }
        return c31317aM93328b.m93323d();
    }

    /* renamed from: d */
    public final void m93338d(String name, C28864h value, C31317a mutablePreferences) throws CorruptionException {
        C28864h.b bVarM85975S = value.m85975S();
        switch (bVarM85975S == null ? -1 : a.f117312a[bVarM85975S.ordinal()]) {
            case -1:
                throw new CorruptionException("Value case is null.", null, 2, null);
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                mutablePreferences.m93317j(C31322f.m93329a(name), Boolean.valueOf(value.m85968K()));
                return;
            case 2:
                mutablePreferences.m93317j(C31322f.m93331c(name), Float.valueOf(value.m85970N()));
                return;
            case 3:
                mutablePreferences.m93317j(C31322f.m93330b(name), Double.valueOf(value.m85969M()));
                return;
            case 4:
                mutablePreferences.m93317j(C31322f.m93332d(name), Integer.valueOf(value.m85971O()));
                return;
            case 5:
                mutablePreferences.m93317j(C31322f.m93333e(name), Long.valueOf(value.m85972P()));
                return;
            case 6:
                AbstractC31320d.a<String> aVarM93334f = C31322f.m93334f(name);
                String strM85973Q = value.m85973Q();
                Intrinsics.checkNotNullExpressionValue(strM85973Q, "value.string");
                mutablePreferences.m93317j(aVarM93334f, strM85973Q);
                return;
            case 7:
                AbstractC31320d.a<Set<String>> aVarM93335g = C31322f.m93335g(name);
                List<String> listM85956H = value.m85974R().m85956H();
                Intrinsics.checkNotNullExpressionValue(listM85956H, "value.stringSet.stringsList");
                mutablePreferences.m93317j(aVarM93335g, CollectionsKt.m123362v1(listM85956H));
                return;
            case 8:
                throw new CorruptionException("Value not set.", null, 2, null);
        }
    }

    @Override // p199e4.InterfaceC23929j
    @NotNull
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public AbstractC31320d mo70365a() {
        return C31321e.m93327a();
    }

    @NotNull
    /* renamed from: f */
    public final String m93340f() {
        return fileExtension;
    }

    /* renamed from: g */
    public final C28864h m93341g(Object value) {
        if (value instanceof Boolean) {
            C28864h c28864hBuild = C28864h.m85967T().m85983p(((Boolean) value).booleanValue()).build();
            Intrinsics.checkNotNullExpressionValue(c28864hBuild, "newBuilder().setBoolean(value).build()");
            return c28864hBuild;
        }
        if (value instanceof Float) {
            C28864h c28864hBuild2 = C28864h.m85967T().m85985r(((Number) value).floatValue()).build();
            Intrinsics.checkNotNullExpressionValue(c28864hBuild2, "newBuilder().setFloat(value).build()");
            return c28864hBuild2;
        }
        if (value instanceof Double) {
            C28864h c28864hBuild3 = C28864h.m85967T().m85984q(((Number) value).doubleValue()).build();
            Intrinsics.checkNotNullExpressionValue(c28864hBuild3, "newBuilder().setDouble(value).build()");
            return c28864hBuild3;
        }
        if (value instanceof Integer) {
            C28864h c28864hBuild4 = C28864h.m85967T().m85986t(((Number) value).intValue()).build();
            Intrinsics.checkNotNullExpressionValue(c28864hBuild4, "newBuilder().setInteger(value).build()");
            return c28864hBuild4;
        }
        if (value instanceof Long) {
            C28864h c28864hBuild5 = C28864h.m85967T().m85987u(((Number) value).longValue()).build();
            Intrinsics.checkNotNullExpressionValue(c28864hBuild5, "newBuilder().setLong(value).build()");
            return c28864hBuild5;
        }
        if (value instanceof String) {
            C28864h c28864hBuild6 = C28864h.m85967T().m85988v((String) value).build();
            Intrinsics.checkNotNullExpressionValue(c28864hBuild6, "newBuilder().setString(value).build()");
            return c28864hBuild6;
        }
        if (!(value instanceof Set)) {
            throw new IllegalStateException(Intrinsics.m123821p("PreferencesSerializer does not support type: ", value.getClass().getName()));
        }
        C28864h c28864hBuild7 = C28864h.m85967T().m85989w(C28863g.m85953I().m85957p((Set) value)).build();
        Intrinsics.checkNotNullExpressionValue(c28864hBuild7, "newBuilder().setStringSet(\n                    StringSet.newBuilder().addAllStrings(value as Set<String>)\n                ).build()");
        return c28864hBuild7;
    }

    @Override // p199e4.InterfaceC23929j
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public Object mo70366b(@NotNull AbstractC31320d abstractC31320d, @NotNull OutputStream outputStream, @NotNull Continuation<? super Unit> continuation) throws IOException {
        Map<AbstractC31320d.a<?>, Object> mapMo93310a = abstractC31320d.mo93310a();
        C28862f.a aVarM85943I = C28862f.m85943I();
        for (Map.Entry<AbstractC31320d.a<?>, Object> entry : mapMo93310a.entrySet()) {
            aVarM85943I.m85949p(entry.getKey().getName(), m93341g(entry.getValue()));
        }
        aVarM85943I.build().m17073i(outputStream);
        return Unit.f159932a;
    }
}
