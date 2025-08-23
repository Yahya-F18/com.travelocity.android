package ma;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import qa.C62139a;
import qa.C62140b;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: Adapters.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\u001a%\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a)\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\b\b\u0000\u0010\u0000*\u00020\u0005*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0012\"\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012\"\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012\"\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0012\"\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012\"\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0012\" \u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0012\u0012\u0004\b \u0010!\"\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020#0\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0012\"\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00110\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010'\"\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00160\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010'\"\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00140\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b+\u0010'\"\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\f0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b-\u0010'\"\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b/\u0010'\"\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u0011018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b2\u00103\"\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u0016018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b5\u00103\"\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u0014018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b7\u00103\"\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\f018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b9\u00103\"\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0005018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b;\u00103¨\u0006="}, m122960d2 = {"T", "Lma/a;", "Lma/x0;", "e", "(Lma/a;)Lma/x0;", "", "Lma/r0;", "b", "(Lma/a;)Lma/r0;", "Lma/o0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/a;)Lma/o0;", "", "buffered", "Lma/s0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lma/a;Z)Lma/s0;", "", "Lma/a;", "StringAdapter", "", "IntAdapter", "", "DoubleAdapter", "", "d", "FloatAdapter", "", "LongAdapter", PhoneLaunchActivity.TAG, "BooleanAdapter", "g", "getAnyAdapter$annotations", "()V", "AnyAdapter", "Lma/a1;", "h", "UploadAdapter", "i", "Lma/r0;", "NullableStringAdapter", "j", "NullableDoubleAdapter", "k", "NullableIntAdapter", "l", "NullableBooleanAdapter", "m", "NullableAnyAdapter", "Lma/c;", "n", "Lma/c;", "ApolloOptionalStringAdapter", "o", "ApolloOptionalDoubleAdapter", "p", "ApolloOptionalIntAdapter", "q", "ApolloOptionalBooleanAdapter", "r", "ApolloOptionalAnyAdapter", "apollo-api"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* renamed from: ma.b */
/* loaded from: classes12.dex */
public final class C46463b {

    /* renamed from: a */
    @JvmField
    @NotNull
    public static final InterfaceC46460a<String> f186407a;

    /* renamed from: b */
    @JvmField
    @NotNull
    public static final InterfaceC46460a<Integer> f186408b;

    /* renamed from: c */
    @JvmField
    @NotNull
    public static final InterfaceC46460a<Double> f186409c;

    /* renamed from: d */
    @JvmField
    @NotNull
    public static final InterfaceC46460a<Float> f186410d;

    /* renamed from: e */
    @JvmField
    @NotNull
    public static final InterfaceC46460a<Long> f186411e;

    /* renamed from: f */
    @JvmField
    @NotNull
    public static final InterfaceC46460a<Boolean> f186412f;

    /* renamed from: g */
    @JvmField
    @NotNull
    public static final InterfaceC46460a<Object> f186413g;

    /* renamed from: h */
    @JvmField
    @NotNull
    public static final InterfaceC46460a<InterfaceC46462a1> f186414h;

    /* renamed from: i */
    @JvmField
    @NotNull
    public static final C46496r0<String> f186415i;

    /* renamed from: j */
    @JvmField
    @NotNull
    public static final C46496r0<Double> f186416j;

    /* renamed from: k */
    @JvmField
    @NotNull
    public static final C46496r0<Integer> f186417k;

    /* renamed from: l */
    @JvmField
    @NotNull
    public static final C46496r0<Boolean> f186418l;

    /* renamed from: m */
    @JvmField
    @NotNull
    public static final C46496r0<Object> f186419m;

    /* renamed from: n */
    @JvmField
    @NotNull
    public static final C46465c<String> f186420n;

    /* renamed from: o */
    @JvmField
    @NotNull
    public static final C46465c<Double> f186421o;

    /* renamed from: p */
    @JvmField
    @NotNull
    public static final C46465c<Integer> f186422p;

    /* renamed from: q */
    @JvmField
    @NotNull
    public static final C46465c<Boolean> f186423q;

    /* renamed from: r */
    @JvmField
    @NotNull
    public static final C46465c<Object> f186424r;

    /* compiled from: Adapters.kt */
    @Metadata(m122959d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"ma/b$a", "Lma/a;", "", "Lqa/f;", "reader", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;)Ljava/lang/Object;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Ljava/lang/Object;)V", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Ljava/lang/Object;", "toJson", "(Lqa/g;Lma/c0;Ljava/lang/Object;)V", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ma.b$a */
    public static final class a implements InterfaceC46460a<Object> {
        /* renamed from: a */
        public final Object m146342a(InterfaceC62144f reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Object objM193572d = C62139a.m193572d(reader);
            Intrinsics.m123812g(objM193572d);
            return objM193572d;
        }

        /* renamed from: b */
        public final void m146343b(InterfaceC62145g writer, Object value) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(value, "value");
            C62140b.m193573a(writer, value);
        }

        @Override // ma.InterfaceC46460a
        public Object fromJson(InterfaceC62144f reader, C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            return m146342a(reader);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(InterfaceC62145g writer, C46466c0 customScalarAdapters, Object value) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            m146343b(writer, value);
        }
    }

    /* compiled from: Adapters.kt */
    @Metadata(m122959d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"ma/b$b", "Lma/a;", "", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljava/lang/Boolean;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Z)V", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ma.b$b */
    public static final class b implements InterfaceC46460a<Boolean> {
        @Override // ma.InterfaceC46460a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean fromJson(InterfaceC62144f reader, C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            return Boolean.valueOf(reader.nextBoolean());
        }

        /* renamed from: b */
        public void m146345b(InterfaceC62145g writer, C46466c0 customScalarAdapters, boolean value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            writer.mo193587f0(value);
        }

        @Override // ma.InterfaceC46460a
        public /* bridge */ /* synthetic */ void toJson(InterfaceC62145g interfaceC62145g, C46466c0 c46466c0, Boolean bool) throws IOException {
            m146345b(interfaceC62145g, c46466c0, bool.booleanValue());
        }
    }

    /* compiled from: Adapters.kt */
    @Metadata(m122959d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"ma/b$c", "Lma/a;", "", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljava/lang/Double;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;D)V", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ma.b$c */
    public static final class c implements InterfaceC46460a<Double> {
        @Override // ma.InterfaceC46460a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Double fromJson(InterfaceC62144f reader, C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            return Double.valueOf(reader.nextDouble());
        }

        /* renamed from: b */
        public void m146347b(InterfaceC62145g writer, C46466c0 customScalarAdapters, double value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            writer.mo193580W(value);
        }

        @Override // ma.InterfaceC46460a
        public /* bridge */ /* synthetic */ void toJson(InterfaceC62145g interfaceC62145g, C46466c0 c46466c0, Double d14) throws IOException {
            m146347b(interfaceC62145g, c46466c0, d14.doubleValue());
        }
    }

    /* compiled from: Adapters.kt */
    @Metadata(m122959d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"ma/b$d", "Lma/a;", "", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljava/lang/Float;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;F)V", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ma.b$d */
    public static final class d implements InterfaceC46460a<Float> {
        @Override // ma.InterfaceC46460a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float fromJson(InterfaceC62144f reader, C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            return Float.valueOf((float) reader.nextDouble());
        }

        /* renamed from: b */
        public void m146349b(InterfaceC62145g writer, C46466c0 customScalarAdapters, float value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            writer.mo193580W(value);
        }

        @Override // ma.InterfaceC46460a
        public /* bridge */ /* synthetic */ void toJson(InterfaceC62145g interfaceC62145g, C46466c0 c46466c0, Float f14) throws IOException {
            m146349b(interfaceC62145g, c46466c0, f14.floatValue());
        }
    }

    /* compiled from: Adapters.kt */
    @Metadata(m122959d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"ma/b$e", "Lma/a;", "", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljava/lang/Integer;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;I)V", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ma.b$e */
    public static final class e implements InterfaceC46460a<Integer> {
        @Override // ma.InterfaceC46460a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer fromJson(InterfaceC62144f reader, C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            return Integer.valueOf(reader.nextInt());
        }

        /* renamed from: b */
        public void m146351b(InterfaceC62145g writer, C46466c0 customScalarAdapters, int value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            writer.mo193578T(value);
        }

        @Override // ma.InterfaceC46460a
        public /* bridge */ /* synthetic */ void toJson(InterfaceC62145g interfaceC62145g, C46466c0 c46466c0, Integer num) throws IOException {
            m146351b(interfaceC62145g, c46466c0, num.intValue());
        }
    }

    /* compiled from: Adapters.kt */
    @Metadata(m122959d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"ma/b$f", "Lma/a;", "", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljava/lang/Long;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;J)V", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ma.b$f */
    public static final class f implements InterfaceC46460a<Long> {
        @Override // ma.InterfaceC46460a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long fromJson(InterfaceC62144f reader, C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            return Long.valueOf(reader.nextLong());
        }

        /* renamed from: b */
        public void m146353b(InterfaceC62145g writer, C46466c0 customScalarAdapters, long value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            writer.mo193577S(value);
        }

        @Override // ma.InterfaceC46460a
        public /* bridge */ /* synthetic */ void toJson(InterfaceC62145g interfaceC62145g, C46466c0 c46466c0, Long l14) throws IOException {
            m146353b(interfaceC62145g, c46466c0, l14.longValue());
        }
    }

    /* compiled from: Adapters.kt */
    @Metadata(m122959d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"ma/b$g", "Lma/a;", "", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljava/lang/String;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljava/lang/String;)V", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ma.b$g */
    public static final class g implements InterfaceC46460a<String> {
        @Override // ma.InterfaceC46460a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String fromJson(InterfaceC62144f reader, C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strNextString = reader.nextString();
            Intrinsics.m123812g(strNextString);
            return strNextString;
        }

        @Override // ma.InterfaceC46460a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void toJson(InterfaceC62145g writer, C46466c0 customScalarAdapters, String value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193576D(value);
        }
    }

    /* compiled from: Adapters.kt */
    @Metadata(m122959d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"ma/b$h", "Lma/a;", "Lma/a1;", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lma/a1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lma/a1;)V", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ma.b$h */
    public static final class h implements InterfaceC46460a<InterfaceC46462a1> {
        @Override // ma.InterfaceC46460a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC46462a1 fromJson(InterfaceC62144f reader, C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            throw new IllegalStateException("File Upload used in output position");
        }

        @Override // ma.InterfaceC46460a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void toJson(InterfaceC62145g writer, C46466c0 customScalarAdapters, InterfaceC46462a1 value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193575B(value);
        }
    }

    static {
        g gVar = new g();
        f186407a = gVar;
        e eVar = new e();
        f186408b = eVar;
        c cVar = new c();
        f186409c = cVar;
        f186410d = new d();
        f186411e = new f();
        b bVar = new b();
        f186412f = bVar;
        a aVar = new a();
        f186413g = aVar;
        f186414h = new h();
        f186415i = m146338b(gVar);
        f186416j = m146338b(cVar);
        f186417k = m146338b(eVar);
        f186418l = m146338b(bVar);
        f186419m = m146338b(aVar);
        f186420n = new C46465c<>(gVar);
        f186421o = new C46465c<>(cVar);
        f186422p = new C46465c<>(eVar);
        f186423q = new C46465c<>(bVar);
        f186424r = new C46465c<>(aVar);
    }

    @JvmName
    @NotNull
    /* renamed from: a */
    public static final <T> C46490o0<T> m146337a(@NotNull InterfaceC46460a<T> interfaceC46460a) {
        Intrinsics.checkNotNullParameter(interfaceC46460a, "<this>");
        return new C46490o0<>(interfaceC46460a);
    }

    @JvmName
    @NotNull
    /* renamed from: b */
    public static final <T> C46496r0<T> m146338b(@NotNull InterfaceC46460a<T> interfaceC46460a) {
        Intrinsics.checkNotNullParameter(interfaceC46460a, "<this>");
        return new C46496r0<>(interfaceC46460a);
    }

    @JvmName
    @NotNull
    /* renamed from: c */
    public static final <T> C46498s0<T> m146339c(@NotNull InterfaceC46460a<T> interfaceC46460a, boolean z14) {
        Intrinsics.checkNotNullParameter(interfaceC46460a, "<this>");
        return new C46498s0<>(interfaceC46460a, z14);
    }

    /* renamed from: d */
    public static /* synthetic */ C46498s0 m146340d(InterfaceC46460a interfaceC46460a, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return m146339c(interfaceC46460a, z14);
    }

    @JvmName
    @NotNull
    /* renamed from: e */
    public static final <T> C46508x0<T> m146341e(@NotNull InterfaceC46460a<T> interfaceC46460a) {
        Intrinsics.checkNotNullParameter(interfaceC46460a, "<this>");
        return new C46508x0<>(interfaceC46460a);
    }
}
