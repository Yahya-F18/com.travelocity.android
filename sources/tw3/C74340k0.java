package tw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nw3.InterfaceC56341c;
import org.jetbrains.annotations.NotNull;
import pw3.AbstractC61524m;
import pw3.InterfaceC61517f;
import qw3.AbstractC63331a;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63335e;
import sw3.AbstractC70099b;
import sw3.AbstractC70113i;
import sw3.InterfaceC70111h;
import sw3.JsonConfiguration;
import uw3.AbstractC76757e;

/* compiled from: StreamingJsonDecoder.kt */
@Metadata(m122959d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0007\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001WB1\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u0012*\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001aH\u0002¢\u0006\u0004\b%\u0010\u001cJ\u000f\u0010&\u001a\u00020\u0010H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J#\u0010.\u001a\u00028\u0000\"\u0004\b\u0000\u0010+2\f\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000,H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u0002002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b3\u0010\u0017J\u000f\u00104\u001a\u00020\u0012H\u0016¢\u0006\u0004\b4\u00105J\u0011\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b7\u00108J=\u0010:\u001a\u00028\u0000\"\u0004\b\u0000\u0010+2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001a2\f\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000,2\b\u00109\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b<\u0010!J\u000f\u0010=\u001a\u00020\u0012H\u0016¢\u0006\u0004\b=\u00105J\u000f\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u001aH\u0016¢\u0006\u0004\bD\u0010\u001cJ\u000f\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u0010H\u0016¢\u0006\u0004\bQ\u0010'J\u0017\u0010S\u001a\u00020R2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020\u001a2\u0006\u0010U\u001a\u00020\nH\u0016¢\u0006\u0004\bV\u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010[R\u0014\u0010\t\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b1\u0010\\R\u001a\u0010`\u001a\u00020]8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010^\u001a\u0004\bW\u0010_R\u0016\u0010b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010aR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010h\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010k\u001a\u0004\u0018\u00010i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010j¨\u0006l"}, m122960d2 = {"Ltw3/k0;", "Lsw3/h;", "", "Lqw3/a;", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "Ltw3/u0;", "mode", "Ltw3/a;", "lexer", "Lpw3/f;", "descriptor", "Ltw3/k0$a;", "discriminatorHolder", "<init>", "(Lsw3/b;Ltw3/u0;Ltw3/a;Lpw3/f;Ltw3/k0$a;)V", "", "unknownKey", "", "S", "(Ltw3/k0$a;Ljava/lang/String;)Z", "", "R", "(Lpw3/f;)V", "K", "()V", "", "N", "()I", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "L", "(Lpw3/f;I)Z", "O", "(Lpw3/f;)I", Element.JSON_PROPERTY_KEY, "Q", "(Ljava/lang/String;)Z", "M", "P", "()Ljava/lang/String;", "Lsw3/i;", "x", "()Lsw3/i;", "T", "Lnw3/c;", "deserializer", "o", "(Lnw3/c;)Ljava/lang/Object;", "Lqw3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lpw3/f;)Lqw3/c;", "b", "F", "()Z", "", "e", "()Ljava/lang/Void;", "previousValue", "q", "(Lpw3/f;ILnw3/c;Ljava/lang/Object;)Ljava/lang/Object;", "E", "C", "", "H", "()B", "", "l", "()S", "y", "", "h", "()J", "", "A", "()F", "", "m", "()D", "", "n", "()C", "p", "Lqw3/e;", "D", "(Lpw3/f;)Lqw3/e;", "enumDescriptor", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsw3/b;", "d", "()Lsw3/b;", "Ltw3/u0;", "Ltw3/a;", "Luw3/e;", "Luw3/e;", "()Luw3/e;", "serializersModule", "I", "currentIndex", PhoneLaunchActivity.TAG, "Ltw3/k0$a;", "Lsw3/g;", "g", "Lsw3/g;", "configuration", "Ltw3/s;", "Ltw3/s;", "elementMarker", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tw3.k0 */
/* loaded from: classes11.dex */
public class C74340k0 extends AbstractC63331a implements InterfaceC70111h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC70099b json;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EnumC74360u0 mode;

    /* renamed from: c, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final JsonReader lexer;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC76757e serializersModule;

    /* renamed from: e, reason: from kotlin metadata */
    public int currentIndex;

    /* renamed from: f, reason: from kotlin metadata */
    public a discriminatorHolder;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final JsonConfiguration configuration;

    /* renamed from: h, reason: from kotlin metadata */
    public final C74355s elementMarker;

    /* compiled from: StreamingJsonDecoder.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Ltw3/k0$a;", "", "", "discriminatorToSkip", "<init>", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tw3.k0$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @JvmField
        public String discriminatorToSkip;

        public a(String str) {
            this.discriminatorToSkip = str;
        }
    }

    /* compiled from: StreamingJsonDecoder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tw3.k0$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f300331a;

        static {
            int[] iArr = new int[EnumC74360u0.values().length];
            try {
                iArr[EnumC74360u0.f300358g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC74360u0.f300359h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC74360u0.f300360i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC74360u0.f300357f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f300331a = iArr;
        }
    }

    public C74340k0(@NotNull AbstractC70099b json, @NotNull EnumC74360u0 mode, @NotNull JsonReader lexer, @NotNull InterfaceC61517f descriptor, a aVar) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.json = json;
        this.mode = mode;
        this.lexer = lexer;
        this.serializersModule = json.getSerializersModule();
        this.currentIndex = -1;
        this.discriminatorHolder = aVar;
        JsonConfiguration configuration = json.getConfiguration();
        this.configuration = configuration;
        this.elementMarker = configuration.getExplicitNulls() ? null : new C74355s(descriptor);
    }

    @Override // qw3.AbstractC63331a, qw3.InterfaceC63335e
    /* renamed from: A */
    public float mo196923A() throws NumberFormatException {
        JsonReader jsonReader = this.lexer;
        String strM234146q = jsonReader.m234146q();
        try {
            float f14 = Float.parseFloat(strM234146q);
            if (this.json.getConfiguration().getAllowSpecialFloatingPointValues()) {
                return f14;
            }
            if (!Float.isInfinite(f14) && !Float.isNaN(f14)) {
                return f14;
            }
            C74357t.m234300l(this.lexer, Float.valueOf(f14));
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            JsonReader.m234113x(jsonReader, "Failed to parse type 'float' for input '" + strM234146q + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // qw3.AbstractC63331a, qw3.InterfaceC63335e
    /* renamed from: C */
    public boolean mo196925C() {
        return this.lexer.m234137g();
    }

    @Override // qw3.AbstractC63331a, qw3.InterfaceC63335e
    @NotNull
    /* renamed from: D */
    public InterfaceC63335e mo196926D(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return C74344m0.m234269b(descriptor) ? new C74353r(this.lexer, this.json) : super.mo196926D(descriptor);
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: E */
    public int mo196988E(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int i14 = b.f300331a[this.mode.ordinal()];
        int iM234260M = i14 != 2 ? i14 != 4 ? m234260M() : m234262O(descriptor) : m234261N();
        if (this.mode != EnumC74360u0.f300359h) {
            this.lexer.path.m234330g(iM234260M);
        }
        return iM234260M;
    }

    @Override // qw3.AbstractC63331a, qw3.InterfaceC63335e
    /* renamed from: F */
    public boolean mo196927F() {
        C74355s c74355s = this.elementMarker;
        return ((c74355s != null ? c74355s.getIsUnmarkedNull() : false) || JsonReader.m234111O(this.lexer, false, 1, null)) ? false : true;
    }

    @Override // qw3.AbstractC63331a, qw3.InterfaceC63335e
    /* renamed from: H */
    public byte mo196929H() {
        long jM234143m = this.lexer.m234143m();
        byte b14 = (byte) jM234143m;
        if (jM234143m == b14) {
            return b14;
        }
        JsonReader.m234113x(this.lexer, "Failed to parse byte for input '" + jM234143m + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: K */
    public final void m234258K() {
        if (this.lexer.mo234120F() != 4) {
            return;
        }
        JsonReader.m234113x(this.lexer, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: L */
    public final boolean m234259L(InterfaceC61517f descriptor, int index) {
        String strM234121G;
        AbstractC70099b abstractC70099b = this.json;
        boolean zMo192115j = descriptor.mo192115j(index);
        InterfaceC61517f interfaceC61517fMo192109d = descriptor.mo192109d(index);
        if (zMo192115j && !interfaceC61517fMo192109d.mo192107b() && this.lexer.m234128N(true)) {
            return true;
        }
        if (!Intrinsics.m123810e(interfaceC61517fMo192109d.getKind(), AbstractC61524m.b.f244614a) || ((interfaceC61517fMo192109d.mo192107b() && this.lexer.m234128N(false)) || (strM234121G = this.lexer.m234121G(this.configuration.getIsLenient())) == null)) {
            return false;
        }
        int iM234317i = C74361v.m234317i(interfaceC61517fMo192109d, abstractC70099b, strM234121G);
        boolean z14 = !abstractC70099b.getConfiguration().getExplicitNulls() && interfaceC61517fMo192109d.mo192107b();
        if (iM234317i == -3 && (zMo192115j || z14)) {
            this.lexer.m234144o();
            return true;
        }
        return false;
    }

    /* renamed from: M */
    public final int m234260M() {
        boolean zM234127M = this.lexer.m234127M();
        if (!this.lexer.mo234135e()) {
            if (!zM234127M || this.json.getConfiguration().getAllowTrailingComma()) {
                return -1;
            }
            C74357t.m234296h(this.lexer, "array");
            throw new KotlinNothingValueException();
        }
        int i14 = this.currentIndex;
        if (i14 != -1 && !zM234127M) {
            JsonReader.m234113x(this.lexer, "Expected end of the array or comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i15 = i14 + 1;
        this.currentIndex = i15;
        return i15;
    }

    /* renamed from: N */
    public final int m234261N() {
        int i14;
        int i15 = this.currentIndex;
        boolean zM234127M = false;
        boolean z14 = i15 % 2 != 0;
        if (!z14) {
            this.lexer.mo234142l(':');
        } else if (i15 != -1) {
            zM234127M = this.lexer.m234127M();
        }
        if (!this.lexer.mo234135e()) {
            if (!zM234127M || this.json.getConfiguration().getAllowTrailingComma()) {
                return -1;
            }
            C74357t.m234297i(this.lexer, null, 1, null);
            throw new KotlinNothingValueException();
        }
        if (!z14) {
            i14 = 1;
        } else if (this.currentIndex == -1) {
            JsonReader jsonReader = this.lexer;
            int i16 = jsonReader.currentPosition;
            if (zM234127M) {
                JsonReader.m234113x(jsonReader, "Unexpected leading comma", i16, null, 4, null);
                throw new KotlinNothingValueException();
            }
            i14 = 1;
        } else {
            JsonReader jsonReader2 = this.lexer;
            i14 = 1;
            int i17 = jsonReader2.currentPosition;
            if (!zM234127M) {
                JsonReader.m234113x(jsonReader2, "Expected comma after the key-value pair", i17, null, 4, null);
                throw new KotlinNothingValueException();
            }
        }
        int i18 = this.currentIndex + i14;
        this.currentIndex = i18;
        return i18;
    }

    /* renamed from: O */
    public final int m234262O(InterfaceC61517f descriptor) {
        int iM234317i;
        boolean zM234127M;
        boolean zM234127M2 = this.lexer.m234127M();
        while (true) {
            boolean z14 = true;
            if (!this.lexer.mo234135e()) {
                if (zM234127M2 && !this.json.getConfiguration().getAllowTrailingComma()) {
                    C74357t.m234297i(this.lexer, null, 1, null);
                    throw new KotlinNothingValueException();
                }
                C74355s c74355s = this.elementMarker;
                if (c74355s != null) {
                    return c74355s.m234286d();
                }
                return -1;
            }
            String strM234263P = m234263P();
            this.lexer.mo234142l(':');
            iM234317i = C74361v.m234317i(descriptor, this.json, strM234263P);
            if (iM234317i == -3) {
                zM234127M = false;
            } else {
                if (!this.configuration.getCoerceInputValues() || !m234259L(descriptor, iM234317i)) {
                    break;
                }
                zM234127M = this.lexer.m234127M();
                z14 = false;
            }
            zM234127M2 = z14 ? m234264Q(strM234263P) : zM234127M;
        }
        C74355s c74355s2 = this.elementMarker;
        if (c74355s2 != null) {
            c74355s2.m234285c(iM234317i);
        }
        return iM234317i;
    }

    /* renamed from: P */
    public final String m234263P() {
        return this.configuration.getIsLenient() ? this.lexer.m234147r() : this.lexer.mo234139i();
    }

    /* renamed from: Q */
    public final boolean m234264Q(String key) {
        if (this.configuration.getIgnoreUnknownKeys() || m234266S(this.discriminatorHolder, key)) {
            this.lexer.m234123I(this.configuration.getIsLenient());
        } else {
            this.lexer.m234115A(key);
        }
        return this.lexer.m234127M();
    }

    /* renamed from: R */
    public final void m234265R(InterfaceC61517f descriptor) {
        while (mo196988E(descriptor) != -1) {
        }
    }

    /* renamed from: S */
    public final boolean m234266S(a aVar, String str) {
        if (aVar == null || !Intrinsics.m123810e(aVar.discriminatorToSkip, str)) {
            return false;
        }
        aVar.discriminatorToSkip = null;
        return true;
    }

    @Override // qw3.InterfaceC63335e, qw3.InterfaceC63333c
    @NotNull
    /* renamed from: a, reason: from getter */
    public AbstractC76757e getSerializersModule() {
        return this.serializersModule;
    }

    @Override // qw3.AbstractC63331a, qw3.InterfaceC63333c
    /* renamed from: b */
    public void mo196932b(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (this.json.getConfiguration().getIgnoreUnknownKeys() && descriptor.getElementsCount() == 0) {
            m234265R(descriptor);
        }
        if (this.lexer.m234127M() && !this.json.getConfiguration().getAllowTrailingComma()) {
            C74357t.m234296h(this.lexer, "");
            throw new KotlinNothingValueException();
        }
        this.lexer.mo234142l(this.mode.end);
        this.lexer.path.m234325b();
    }

    @Override // qw3.AbstractC63331a, qw3.InterfaceC63335e
    @NotNull
    /* renamed from: c */
    public InterfaceC63333c mo196933c(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        EnumC74360u0 enumC74360u0M234323b = C74362v0.m234323b(this.json, descriptor);
        this.lexer.path.m234326c(descriptor);
        this.lexer.mo234142l(enumC74360u0M234323b.begin);
        m234258K();
        int i14 = b.f300331a[enumC74360u0M234323b.ordinal()];
        return (i14 == 1 || i14 == 2 || i14 == 3) ? new C74340k0(this.json, enumC74360u0M234323b, this.lexer, descriptor, this.discriminatorHolder) : (this.mode == enumC74360u0M234323b && this.json.getConfiguration().getExplicitNulls()) ? this : new C74340k0(this.json, enumC74360u0M234323b, this.lexer, descriptor, this.discriminatorHolder);
    }

    @Override // sw3.InterfaceC70111h
    @NotNull
    /* renamed from: d, reason: from getter */
    public final AbstractC70099b getJson() {
        return this.json;
    }

    @Override // qw3.AbstractC63331a, qw3.InterfaceC63335e
    /* renamed from: e */
    public Void mo196934e() {
        return null;
    }

    @Override // qw3.AbstractC63331a, qw3.InterfaceC63335e
    /* renamed from: h */
    public long mo196937h() {
        return this.lexer.m234143m();
    }

    @Override // qw3.AbstractC63331a, qw3.InterfaceC63335e
    /* renamed from: j */
    public int mo196939j(@NotNull InterfaceC61517f enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        return C74361v.m234318j(enumDescriptor, this.json, mo196945p(), " at path " + this.lexer.path.m234324a());
    }

    @Override // qw3.AbstractC63331a, qw3.InterfaceC63335e
    /* renamed from: l */
    public short mo196941l() {
        long jM234143m = this.lexer.m234143m();
        short s14 = (short) jM234143m;
        if (jM234143m == s14) {
            return s14;
        }
        JsonReader.m234113x(this.lexer, "Failed to parse short for input '" + jM234143m + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // qw3.AbstractC63331a, qw3.InterfaceC63335e
    /* renamed from: m */
    public double mo196942m() throws NumberFormatException {
        JsonReader jsonReader = this.lexer;
        String strM234146q = jsonReader.m234146q();
        try {
            double d14 = Double.parseDouble(strM234146q);
            if (this.json.getConfiguration().getAllowSpecialFloatingPointValues()) {
                return d14;
            }
            if (!Double.isInfinite(d14) && !Double.isNaN(d14)) {
                return d14;
            }
            C74357t.m234300l(this.lexer, Double.valueOf(d14));
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            JsonReader.m234113x(jsonReader, "Failed to parse type 'double' for input '" + strM234146q + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // qw3.AbstractC63331a, qw3.InterfaceC63335e
    /* renamed from: n */
    public char mo196943n() {
        String strM234146q = this.lexer.m234146q();
        if (strM234146q.length() == 1) {
            return strM234146q.charAt(0);
        }
        JsonReader.m234113x(this.lexer, "Expected single char, but got '" + strM234146q + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x015b  */
    @Override // qw3.AbstractC63331a, qw3.InterfaceC63335e
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> T mo196944o(@org.jetbrains.annotations.NotNull nw3.InterfaceC56341c<? extends T> r12) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tw3.C74340k0.mo196944o(nw3.c):java.lang.Object");
    }

    @Override // qw3.AbstractC63331a, qw3.InterfaceC63335e
    @NotNull
    /* renamed from: p */
    public String mo196945p() {
        return this.configuration.getIsLenient() ? this.lexer.m234147r() : this.lexer.m234144o();
    }

    @Override // qw3.AbstractC63331a, qw3.InterfaceC63333c
    /* renamed from: q */
    public <T> T mo196946q(@NotNull InterfaceC61517f descriptor, int index, @NotNull InterfaceC56341c<? extends T> deserializer, T previousValue) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        boolean z14 = this.mode == EnumC74360u0.f300359h && (index & 1) == 0;
        if (z14) {
            this.lexer.path.m234327d();
        }
        T t14 = (T) super.mo196946q(descriptor, index, deserializer, previousValue);
        if (z14) {
            this.lexer.path.m234329f(t14);
        }
        return t14;
    }

    @Override // sw3.InterfaceC70111h
    @NotNull
    /* renamed from: x */
    public AbstractC70113i mo218791x() {
        return new C74334h0(this.json.getConfiguration(), this.lexer).m234217e();
    }

    @Override // qw3.AbstractC63331a, qw3.InterfaceC63335e
    /* renamed from: y */
    public int mo196953y() {
        long jM234143m = this.lexer.m234143m();
        int i14 = (int) jM234143m;
        if (jM234143m == i14) {
            return i14;
        }
        JsonReader.m234113x(this.lexer, "Failed to parse int for input '" + jM234143m + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }
}
