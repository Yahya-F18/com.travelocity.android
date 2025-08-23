package sw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56341c;
import nw3.InterfaceC56342c0;
import nw3.InterfaceC56356q;
import org.jetbrains.annotations.NotNull;
import tw3.C74320a0;
import tw3.C74340k0;
import tw3.C74346n0;
import tw3.C74348o0;
import tw3.C74349p;
import tw3.C74358t0;
import tw3.C74366z;
import tw3.EnumC74360u0;
import uw3.AbstractC76757e;
import uw3.C76759g;

/* compiled from: Json.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00152\u00020\u0001:\u0001\u0019B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u00020\f\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\b\b\u0001\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0015\u001a\u00020\u0014\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\b\b\u0001\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR \u0010%\u001a\u00020\u001f8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\r\u0010 \u0012\u0004\b#\u0010$\u001a\u0004\b!\u0010\"\u0082\u0001\u0002&'¨\u0006("}, m122960d2 = {"Lsw3/b;", "Lnw3/c0;", "Lsw3/g;", "configuration", "Luw3/e;", "serializersModule", "<init>", "(Lsw3/g;Luw3/e;)V", "T", "Lnw3/q;", "serializer", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lnw3/q;Ljava/lang/Object;)Ljava/lang/String;", "Lnw3/c;", "deserializer", "string", "b", "(Lnw3/c;Ljava/lang/String;)Ljava/lang/Object;", "Lsw3/i;", "d", "(Lnw3/q;Ljava/lang/Object;)Lsw3/i;", "g", "(Ljava/lang/String;)Lsw3/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsw3/g;", "e", "()Lsw3/g;", "Luw3/e;", "()Luw3/e;", "Ltw3/p;", "Ltw3/p;", PhoneLaunchActivity.TAG, "()Ltw3/p;", "get_schemaCache$kotlinx_serialization_json$annotations", "()V", "_schemaCache", "Lsw3/b$a;", "Lsw3/u;", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sw3.b */
/* loaded from: classes11.dex */
public abstract class AbstractC70099b implements InterfaceC56342c0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final JsonConfiguration configuration;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC76757e serializersModule;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C74349p _schemaCache;

    /* compiled from: Json.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lsw3/b$a;", "Lsw3/b;", "<init>", "()V", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sw3.b$a, reason: from kotlin metadata */
    public static final class Companion extends AbstractC70099b {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
            super(new JsonConfiguration(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, 131071, null), C76759g.m240498a(), null);
        }
    }

    public /* synthetic */ AbstractC70099b(JsonConfiguration jsonConfiguration, AbstractC76757e abstractC76757e, DefaultConstructorMarker defaultConstructorMarker) {
        this(jsonConfiguration, abstractC76757e);
    }

    @Override // nw3.InterfaceC56353n
    @NotNull
    /* renamed from: a, reason: from getter */
    public AbstractC76757e getSerializersModule() {
        return this.serializersModule;
    }

    @Override // nw3.InterfaceC56342c0
    /* renamed from: b */
    public final <T> T mo175548b(@NotNull InterfaceC56341c<? extends T> deserializer, @NotNull String string) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(string, "string");
        C74346n0 c74346n0M234273a = C74348o0.m234273a(this, string);
        T t14 = (T) new C74340k0(this, EnumC74360u0.f300357f, c74346n0M234273a, deserializer.getDescriptor(), null).mo196944o(deserializer);
        c74346n0M234273a.m234151v();
        return t14;
    }

    @Override // nw3.InterfaceC56342c0
    @NotNull
    /* renamed from: c */
    public final <T> String mo175549c(@NotNull InterfaceC56356q<? super T> serializer, T value) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        C74320a0 c74320a0 = new C74320a0();
        try {
            C74366z.m234331a(this, c74320a0, serializer, value);
            return c74320a0.toString();
        } finally {
            c74320a0.m234160g();
        }
    }

    @NotNull
    /* renamed from: d */
    public final <T> AbstractC70113i m218740d(@NotNull InterfaceC56356q<? super T> serializer, T value) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        return C74358t0.m234305d(this, value, serializer);
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final JsonConfiguration getConfiguration() {
        return this.configuration;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final C74349p get_schemaCache() {
        return this._schemaCache;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC70113i m218743g(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return (AbstractC70113i) mo175548b(C70123r.f280720a, string);
    }

    public AbstractC70099b(JsonConfiguration jsonConfiguration, AbstractC76757e abstractC76757e) {
        this.configuration = jsonConfiguration;
        this.serializersModule = abstractC76757e;
        this._schemaCache = new C74349p();
    }
}
