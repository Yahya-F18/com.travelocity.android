package tw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nw3.InterfaceC56356q;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.AbstractC63332b;
import qw3.InterfaceC63334d;
import qw3.InterfaceC63336f;
import sw3.AbstractC70099b;
import sw3.InterfaceC70125t;
import sw3.JsonConfiguration;
import uw3.AbstractC76757e;

/* compiled from: StreamingJsonEncoder.kt */
@Metadata(m122959d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB1\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t¢\u0006\u0004\b\u000b\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001c\u001a\u00020\u001b\"\u0004\b\u0000\u0010\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\u001a\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010\u0016JA\u0010%\u001a\u00020\u001b\"\b\b\u0000\u0010\u0017*\u00020$2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\b\u0010\u001a\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u001bH\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0014H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020<H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020BH\u0016¢\u0006\u0004\bC\u0010DJ\u001f\u0010F\u001a\u00020\u001b2\u0006\u0010E\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\bF\u0010GJ\u001f\u0010J\u001a\u00020\u001b2\u0006\u0010H\u001a\u00020B2\u0006\u0010I\u001a\u00020BH\u0002¢\u0006\u0004\bJ\u0010KR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010N\u001a\u0004\bO\u0010PR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010QR\u001e\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010RR\u001a\u0010V\u001a\u00020S8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u0010T\u001a\u0004\bL\u0010UR\u0014\u0010Y\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010XR\u0016\u0010[\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010ZR\u0018\u0010]\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010\\¨\u0006`"}, m122960d2 = {"Ltw3/l0;", "Lsw3/t;", "Lqw3/b;", "Ltw3/j;", "composer", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "Ltw3/u0;", "mode", "", "modeReuseCache", "<init>", "(Ltw3/j;Lsw3/b;Ltw3/u0;[Lsw3/t;)V", "Ltw3/q;", "output", "(Ltw3/q;Lsw3/b;Ltw3/u0;[Lsw3/t;)V", "Lpw3/f;", "descriptor", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "F", "(Lpw3/f;I)Z", "T", "Lnw3/q;", "serializer", "value", "", PhoneLaunchActivity.TAG, "(Lnw3/q;Ljava/lang/Object;)V", "Lqw3/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lpw3/f;)Lqw3/d;", "b", "(Lpw3/f;)V", "G", "", "z", "(Lpw3/f;ILnw3/q;Ljava/lang/Object;)V", "Lqw3/f;", "n", "(Lpw3/f;)Lqw3/f;", "A", "()V", "h", "(Z)V", "", "e", "(B)V", "", "g", "(S)V", "p", "(I)V", "", "y", "(J)V", "", "m", "(F)V", "", "u", "(D)V", "", "B", "(C)V", "", "s", "(Ljava/lang/String;)V", "enumDescriptor", "l", "(Lpw3/f;I)V", "discriminator", "serialName", "J", "(Ljava/lang/String;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltw3/j;", "Lsw3/b;", "d", "()Lsw3/b;", "Ltw3/u0;", "[Lsw3/t;", "Luw3/e;", "Luw3/e;", "()Luw3/e;", "serializersModule", "Lsw3/g;", "Lsw3/g;", "configuration", "Z", "forceQuoting", "Ljava/lang/String;", "polymorphicDiscriminator", "i", "polymorphicSerialName", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tw3.l0 */
/* loaded from: classes11.dex */
public final class C74342l0 extends AbstractC63332b implements InterfaceC70125t {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C74337j composer;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC70099b json;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EnumC74360u0 mode;

    /* renamed from: d, reason: from kotlin metadata */
    public final InterfaceC70125t[] modeReuseCache;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AbstractC76757e serializersModule;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final JsonConfiguration configuration;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean forceQuoting;

    /* renamed from: h, reason: from kotlin metadata */
    public String polymorphicDiscriminator;

    /* renamed from: i, reason: from kotlin metadata */
    public String polymorphicSerialName;

    /* compiled from: StreamingJsonEncoder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tw3.l0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f300342a;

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
            f300342a = iArr;
        }
    }

    public C74342l0(@NotNull C74337j composer, @NotNull AbstractC70099b json, @NotNull EnumC74360u0 mode, InterfaceC70125t[] interfaceC70125tArr) {
        Intrinsics.checkNotNullParameter(composer, "composer");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.composer = composer;
        this.json = json;
        this.mode = mode;
        this.modeReuseCache = interfaceC70125tArr;
        this.serializersModule = getJson().getSerializersModule();
        this.configuration = getJson().getConfiguration();
        int iOrdinal = mode.ordinal();
        if (interfaceC70125tArr != null) {
            InterfaceC70125t interfaceC70125t = interfaceC70125tArr[iOrdinal];
            if (interfaceC70125t == null && interfaceC70125t == this) {
                return;
            }
            interfaceC70125tArr[iOrdinal] = this;
        }
    }

    @Override // qw3.AbstractC63332b, qw3.InterfaceC63336f
    /* renamed from: A */
    public void mo196955A() {
        this.composer.m234244k("null");
    }

    @Override // qw3.AbstractC63332b, qw3.InterfaceC63336f
    /* renamed from: B */
    public void mo196956B(char value) {
        mo196980s(String.valueOf(value));
    }

    @Override // qw3.AbstractC63332b, qw3.InterfaceC63334d
    /* renamed from: F */
    public boolean mo196960F(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.configuration.getEncodeDefaults();
    }

    @Override // qw3.AbstractC63332b
    /* renamed from: G */
    public boolean mo196961G(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int i14 = a.f300342a[this.mode.ordinal()];
        if (i14 != 1) {
            boolean z14 = false;
            if (i14 != 2) {
                if (i14 != 3) {
                    if (!this.composer.getWritingFirst()) {
                        this.composer.m234239f(',');
                    }
                    this.composer.mo234236c();
                    mo196980s(C74361v.m234316h(descriptor, getJson(), index));
                    this.composer.m234239f(':');
                    this.composer.mo234249p();
                } else {
                    if (index == 0) {
                        this.forceQuoting = true;
                    }
                    if (index == 1) {
                        this.composer.m234239f(',');
                        this.composer.mo234249p();
                        this.forceQuoting = false;
                    }
                }
            } else if (this.composer.getWritingFirst()) {
                this.forceQuoting = true;
                this.composer.mo234236c();
            } else {
                if (index % 2 == 0) {
                    this.composer.m234239f(',');
                    this.composer.mo234236c();
                    z14 = true;
                } else {
                    this.composer.m234239f(':');
                    this.composer.mo234249p();
                }
                this.forceQuoting = z14;
            }
        } else {
            if (!this.composer.getWritingFirst()) {
                this.composer.m234239f(',');
            }
            this.composer.mo234236c();
        }
        return true;
    }

    /* renamed from: J */
    public final void m234267J(String discriminator, String serialName) {
        this.composer.mo234236c();
        mo196980s(discriminator);
        this.composer.m234239f(':');
        this.composer.mo234249p();
        mo196980s(serialName);
    }

    @Override // qw3.InterfaceC63336f
    @NotNull
    /* renamed from: a, reason: from getter */
    public AbstractC76757e getSerializersModule() {
        return this.serializersModule;
    }

    @Override // qw3.AbstractC63332b, qw3.InterfaceC63334d
    /* renamed from: b */
    public void mo196964b(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (this.mode.end != 0) {
            this.composer.mo234250q();
            this.composer.mo234237d();
            this.composer.m234239f(this.mode.end);
        }
    }

    @Override // qw3.AbstractC63332b, qw3.InterfaceC63336f
    @NotNull
    /* renamed from: c */
    public InterfaceC63334d mo196965c(@NotNull InterfaceC61517f descriptor) {
        InterfaceC70125t interfaceC70125t;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        EnumC74360u0 enumC74360u0M234323b = C74362v0.m234323b(getJson(), descriptor);
        char c14 = enumC74360u0M234323b.begin;
        if (c14 != 0) {
            this.composer.m234239f(c14);
            this.composer.mo234235b();
        }
        String str = this.polymorphicDiscriminator;
        if (str != null) {
            String serialName = this.polymorphicSerialName;
            if (serialName == null) {
                serialName = descriptor.getSerialName();
            }
            m234267J(str, serialName);
            this.polymorphicDiscriminator = null;
            this.polymorphicSerialName = null;
        }
        if (this.mode == enumC74360u0M234323b) {
            return this;
        }
        InterfaceC70125t[] interfaceC70125tArr = this.modeReuseCache;
        return (interfaceC70125tArr == null || (interfaceC70125t = interfaceC70125tArr[enumC74360u0M234323b.ordinal()]) == null) ? new C74342l0(this.composer, getJson(), enumC74360u0M234323b, this.modeReuseCache) : interfaceC70125t;
    }

    @Override // sw3.InterfaceC70125t
    @NotNull
    /* renamed from: d, reason: from getter */
    public AbstractC70099b getJson() {
        return this.json;
    }

    @Override // qw3.AbstractC63332b, qw3.InterfaceC63336f
    /* renamed from: e */
    public void mo196966e(byte value) {
        if (this.forceQuoting) {
            mo196980s(String.valueOf((int) value));
        } else {
            this.composer.mo234238e(value);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    @Override // qw3.AbstractC63332b, qw3.InterfaceC63336f
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> void mo196967f(@org.jetbrains.annotations.NotNull nw3.InterfaceC56356q<? super T> r4, T r5) {
        /*
            r3 = this;
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            sw3.b r0 = r3.getJson()
            sw3.g r0 = r0.getConfiguration()
            boolean r0 = r0.getUseArrayPolymorphism()
            if (r0 == 0) goto L17
            r4.serialize(r3, r5)
            return
        L17:
            boolean r0 = r4 instanceof rw3.AbstractC66193b
            if (r0 == 0) goto L2c
            sw3.b r1 = r3.getJson()
            sw3.g r1 = r1.getConfiguration()
            sw3.a r1 = r1.getClassDiscriminatorMode()
            sw3.a r2 = sw3.EnumC70097a.f280659d
            if (r1 == r2) goto L74
            goto L61
        L2c:
            sw3.b r1 = r3.getJson()
            sw3.g r1 = r1.getConfiguration()
            sw3.a r1 = r1.getClassDiscriminatorMode()
            int[] r2 = tw3.C74336i0.a.f300316a
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 1
            if (r1 == r2) goto L74
            r2 = 2
            if (r1 == r2) goto L74
            r2 = 3
            if (r1 != r2) goto L6e
            pw3.f r1 = r4.getDescriptor()
            pw3.m r1 = r1.getKind()
            pw3.n$a r2 = pw3.AbstractC61525n.a.f244615a
            boolean r2 = kotlin.jvm.internal.Intrinsics.m123810e(r1, r2)
            if (r2 != 0) goto L61
            pw3.n$d r2 = pw3.AbstractC61525n.d.f244618a
            boolean r1 = kotlin.jvm.internal.Intrinsics.m123810e(r1, r2)
            if (r1 == 0) goto L74
        L61:
            pw3.f r1 = r4.getDescriptor()
            sw3.b r2 = r3.getJson()
            java.lang.String r1 = tw3.C74336i0.m234232c(r1, r2)
            goto L75
        L6e:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L74:
            r1 = 0
        L75:
            if (r0 == 0) goto Lbb
            r0 = r4
            rw3.b r0 = (rw3.AbstractC66193b) r0
            if (r5 == 0) goto L97
            nw3.q r0 = nw3.C56348i.m175556b(r0, r3, r5)
            if (r1 == 0) goto L85
            tw3.C74336i0.m234230a(r4, r0, r1)
        L85:
            pw3.f r4 = r0.getDescriptor()
            pw3.m r4 = r4.getKind()
            tw3.C74336i0.m234231b(r4)
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.encodePolymorphically>"
            kotlin.jvm.internal.Intrinsics.m123813h(r0, r4)
            r4 = r0
            goto Lbb
        L97:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Value for serializer "
            r3.append(r4)
            pw3.f r4 = r0.getDescriptor()
            r3.append(r4)
            java.lang.String r4 = " should always be non-null. Please report issue to the kotlinx.serialization tracker."
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        Lbb:
            if (r1 == 0) goto Lc9
            pw3.f r0 = r4.getDescriptor()
            java.lang.String r0 = r0.getSerialName()
            r3.polymorphicDiscriminator = r1
            r3.polymorphicSerialName = r0
        Lc9:
            r4.serialize(r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tw3.C74342l0.mo196967f(nw3.q, java.lang.Object):void");
    }

    @Override // qw3.AbstractC63332b, qw3.InterfaceC63336f
    /* renamed from: g */
    public void mo196968g(short value) {
        if (this.forceQuoting) {
            mo196980s(String.valueOf((int) value));
        } else {
            this.composer.mo234245l(value);
        }
    }

    @Override // qw3.AbstractC63332b, qw3.InterfaceC63336f
    /* renamed from: h */
    public void mo196969h(boolean value) {
        if (this.forceQuoting) {
            mo196980s(String.valueOf(value));
        } else {
            this.composer.m234246m(value);
        }
    }

    @Override // qw3.AbstractC63332b, qw3.InterfaceC63336f
    /* renamed from: l */
    public void mo196973l(@NotNull InterfaceC61517f enumDescriptor, int index) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        mo196980s(enumDescriptor.mo192111f(index));
    }

    @Override // qw3.AbstractC63332b, qw3.InterfaceC63336f
    /* renamed from: m */
    public void mo196974m(float value) {
        if (this.forceQuoting) {
            mo196980s(String.valueOf(value));
        } else {
            this.composer.m234241h(value);
        }
        if (this.configuration.getAllowSpecialFloatingPointValues()) {
            return;
        }
        if (Float.isInfinite(value) || Float.isNaN(value)) {
            throw C74357t.m234290b(Float.valueOf(value), this.composer.writer.toString());
        }
    }

    @Override // qw3.AbstractC63332b, qw3.InterfaceC63336f
    @NotNull
    /* renamed from: n */
    public InterfaceC63336f mo196975n(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (C74344m0.m234269b(descriptor)) {
            C74337j c74341l = this.composer;
            if (!(c74341l instanceof C74341l)) {
                c74341l = new C74341l(c74341l.writer, this.forceQuoting);
            }
            return new C74342l0(c74341l, getJson(), this.mode, (InterfaceC70125t[]) null);
        }
        if (C74344m0.m234268a(descriptor)) {
            C74337j c74339k = this.composer;
            if (!(c74339k instanceof C74339k)) {
                c74339k = new C74339k(c74339k.writer, this.forceQuoting);
            }
            return new C74342l0(c74339k, getJson(), this.mode, (InterfaceC70125t[]) null);
        }
        if (this.polymorphicDiscriminator == null) {
            return super.mo196975n(descriptor);
        }
        this.polymorphicSerialName = descriptor.getSerialName();
        return this;
    }

    @Override // qw3.AbstractC63332b, qw3.InterfaceC63336f
    /* renamed from: p */
    public void mo196977p(int value) {
        if (this.forceQuoting) {
            mo196980s(String.valueOf(value));
        } else {
            this.composer.mo234242i(value);
        }
    }

    @Override // qw3.AbstractC63332b, qw3.InterfaceC63336f
    /* renamed from: s */
    public void mo196980s(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.composer.mo234247n(value);
    }

    @Override // qw3.AbstractC63332b, qw3.InterfaceC63336f
    /* renamed from: u */
    public void mo196982u(double value) {
        if (this.forceQuoting) {
            mo196980s(String.valueOf(value));
        } else {
            this.composer.m234240g(value);
        }
        if (this.configuration.getAllowSpecialFloatingPointValues()) {
            return;
        }
        if (Double.isInfinite(value) || Double.isNaN(value)) {
            throw C74357t.m234290b(Double.valueOf(value), this.composer.writer.toString());
        }
    }

    @Override // qw3.AbstractC63332b, qw3.InterfaceC63336f
    /* renamed from: y */
    public void mo196986y(long value) {
        if (this.forceQuoting) {
            mo196980s(String.valueOf(value));
        } else {
            this.composer.mo234243j(value);
        }
    }

    @Override // qw3.AbstractC63332b, qw3.InterfaceC63334d
    /* renamed from: z */
    public <T> void mo196987z(@NotNull InterfaceC61517f descriptor, int index, @NotNull InterfaceC56356q<? super T> serializer, T value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (value != null || this.configuration.getExplicitNulls()) {
            super.mo196987z(descriptor, index, serializer, value);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C74342l0(@NotNull InterfaceC74351q output, @NotNull AbstractC70099b json, @NotNull EnumC74360u0 mode, @NotNull InterfaceC70125t[] modeReuseCache) {
        this(C74345n.m234270a(output, json), json, mode, modeReuseCache);
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(modeReuseCache, "modeReuseCache");
    }
}
