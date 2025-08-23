package com.expedia.bookings.data.sdui;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import nw3.C56352m;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66281s2;

/* compiled from: SDUIPageLoadTracking.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00112\u00020\u0001:\u0004\u0012\u0013\u0014\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0002\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0001\u0003\u0015\u0016\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues;", "", "<init>", "()V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues;Lqw3/d;Lpw3/f;)V", "Companion", "EVar", "Prop", "Other", "Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues$EVar;", "Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues$Other;", "Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues$Prop;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public abstract class SDUIAnalyticsValues {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<InterfaceC56343d<Object>> $cachedSerializer$delegate = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new Function0() { // from class: com.expedia.bookings.data.sdui.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SDUIAnalyticsValues._init_$_anonymous_();
        }
    });

    /* compiled from: SDUIPageLoadTracking.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ InterfaceC56343d get$cachedSerializer() {
            return (InterfaceC56343d) SDUIAnalyticsValues.$cachedSerializer$delegate.getValue();
        }

        @NotNull
        public final InterfaceC56343d<SDUIAnalyticsValues> serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: SDUIPageLoadTracking.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002'&B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0006\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J$\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0018J\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0016J\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0018¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues$EVar;", "Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues;", "", Element.JSON_PROPERTY_KEY, "", "value", "<init>", "(ILjava/lang/String;)V", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(IILjava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues$EVar;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()I", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues$EVar;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getKey", "Ljava/lang/String;", "getValue", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class EVar extends SDUIAnalyticsValues {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private final int key;

        @NotNull
        private final String value;

        /* compiled from: SDUIPageLoadTracking.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues$EVar$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues$EVar;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<EVar> serializer() {
                return SDUIAnalyticsValues$EVar$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ EVar(int i14, int i15, String str, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (3 != (i14 & 3)) {
                C66206d2.m207664a(i14, 3, SDUIAnalyticsValues$EVar$$serializer.INSTANCE.getDescriptor());
            }
            this.key = i15;
            this.value = str;
        }

        public static /* synthetic */ EVar copy$default(EVar eVar, int i14, String str, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                i14 = eVar.key;
            }
            if ((i15 & 2) != 0) {
                str = eVar.value;
            }
            return eVar.copy(i14, str);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$ExpediaBookings_release(EVar self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            SDUIAnalyticsValues.write$Self(self, output, serialDesc);
            output.mo196971j(serialDesc, 0, self.key);
            output.mo196984w(serialDesc, 1, self.value);
        }

        /* renamed from: component1, reason: from getter */
        public final int getKey() {
            return this.key;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final EVar copy(int key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new EVar(key, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EVar)) {
                return false;
            }
            EVar eVar = (EVar) other;
            return this.key == eVar.key && Intrinsics.m123810e(this.value, eVar.value);
        }

        public final int getKey() {
            return this.key;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return (Integer.hashCode(this.key) * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "EVar(key=" + this.key + ", value=" + this.value + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EVar(int i14, @NotNull String value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.key = i14;
            this.value = value;
        }
    }

    /* compiled from: SDUIPageLoadTracking.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002&%B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J$\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u0016¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues$Other;", "Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues;", "", Element.JSON_PROPERTY_KEY, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues$Other;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues$Other;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getKey", "getValue", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class Other extends SDUIAnalyticsValues {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final String key;

        @NotNull
        private final String value;

        /* compiled from: SDUIPageLoadTracking.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues$Other$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues$Other;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<Other> serializer() {
                return SDUIAnalyticsValues$Other$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Other(int i14, String str, String str2, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (3 != (i14 & 3)) {
                C66206d2.m207664a(i14, 3, SDUIAnalyticsValues$Other$$serializer.INSTANCE.getDescriptor());
            }
            this.key = str;
            this.value = str2;
        }

        public static /* synthetic */ Other copy$default(Other other, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = other.key;
            }
            if ((i14 & 2) != 0) {
                str2 = other.value;
            }
            return other.copy(str, str2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$ExpediaBookings_release(Other self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            SDUIAnalyticsValues.write$Self(self, output, serialDesc);
            output.mo196984w(serialDesc, 0, self.key);
            output.mo196984w(serialDesc, 1, self.value);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final Other copy(@NotNull String key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            return new Other(key, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Other)) {
                return false;
            }
            Other other2 = (Other) other;
            return Intrinsics.m123810e(this.key, other2.key) && Intrinsics.m123810e(this.value, other2.value);
        }

        @NotNull
        public final String getKey() {
            return this.key;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "Other(key=" + this.key + ", value=" + this.value + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Other(@NotNull String key, @NotNull String value) {
            super(null);
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.key = key;
            this.value = value;
        }
    }

    /* compiled from: SDUIPageLoadTracking.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002'&B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0006\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J$\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0018J\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0016J\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0018¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues$Prop;", "Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues;", "", Element.JSON_PROPERTY_KEY, "", "value", "<init>", "(ILjava/lang/String;)V", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(IILjava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues$Prop;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()I", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues$Prop;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getKey", "Ljava/lang/String;", "getValue", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class Prop extends SDUIAnalyticsValues {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private final int key;

        @NotNull
        private final String value;

        /* compiled from: SDUIPageLoadTracking.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues$Prop$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues$Prop;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<Prop> serializer() {
                return SDUIAnalyticsValues$Prop$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Prop(int i14, int i15, String str, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (3 != (i14 & 3)) {
                C66206d2.m207664a(i14, 3, SDUIAnalyticsValues$Prop$$serializer.INSTANCE.getDescriptor());
            }
            this.key = i15;
            this.value = str;
        }

        public static /* synthetic */ Prop copy$default(Prop prop, int i14, String str, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                i14 = prop.key;
            }
            if ((i15 & 2) != 0) {
                str = prop.value;
            }
            return prop.copy(i14, str);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$ExpediaBookings_release(Prop self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            SDUIAnalyticsValues.write$Self(self, output, serialDesc);
            output.mo196971j(serialDesc, 0, self.key);
            output.mo196984w(serialDesc, 1, self.value);
        }

        /* renamed from: component1, reason: from getter */
        public final int getKey() {
            return this.key;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final Prop copy(int key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new Prop(key, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Prop)) {
                return false;
            }
            Prop prop = (Prop) other;
            return this.key == prop.key && Intrinsics.m123810e(this.value, prop.value);
        }

        public final int getKey() {
            return this.key;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return (Integer.hashCode(this.key) * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "Prop(key=" + this.key + ", value=" + this.value + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Prop(int i14, @NotNull String value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.key = i14;
            this.value = value;
        }
    }

    public /* synthetic */ SDUIAnalyticsValues(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC56343d _init_$_anonymous_() {
        return new C56352m("com.expedia.bookings.data.sdui.SDUIAnalyticsValues", Reflection.m123839c(SDUIAnalyticsValues.class), new KClass[]{Reflection.m123839c(EVar.class), Reflection.m123839c(Other.class), Reflection.m123839c(Prop.class)}, new InterfaceC56343d[]{SDUIAnalyticsValues$EVar$$serializer.INSTANCE, SDUIAnalyticsValues$Other$$serializer.INSTANCE, SDUIAnalyticsValues$Prop$$serializer.INSTANCE}, new Annotation[0]);
    }

    private SDUIAnalyticsValues() {
    }

    public /* synthetic */ SDUIAnalyticsValues(int i14, C66281s2 c66281s2) {
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(SDUIAnalyticsValues self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
    }
}
