package com.expedia.trips.local.itinbuilder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import rw3.C66206d2;
import rw3.C66281s2;

/* compiled from: TripItinBuilderPreferencesEntity.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\f\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0015¨\u0006$"}, m122960d2 = {"Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferences;", "", "", "aiEnhancementDisabled", "<init>", "(Z)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(IZLrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$trips_release", "(Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferences;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Z", "copy", "(Z)Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferences;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getAiEnhancementDisabled", "Companion", "$serializer", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes6.dex */
public final /* data */ class TripItinBuilderPreferences {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final boolean aiEnhancementDisabled;

    /* compiled from: TripItinBuilderPreferencesEntity.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferences$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferences;", "serializer", "()Lnw3/d;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<TripItinBuilderPreferences> serializer() {
            return TripItinBuilderPreferences$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ TripItinBuilderPreferences(int i14, boolean z14, C66281s2 c66281s2) {
        if (1 != (i14 & 1)) {
            C66206d2.m207664a(i14, 1, TripItinBuilderPreferences$$serializer.INSTANCE.getDescriptor());
        }
        this.aiEnhancementDisabled = z14;
    }

    public static /* synthetic */ TripItinBuilderPreferences copy$default(TripItinBuilderPreferences tripItinBuilderPreferences, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = tripItinBuilderPreferences.aiEnhancementDisabled;
        }
        return tripItinBuilderPreferences.copy(z14);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getAiEnhancementDisabled() {
        return this.aiEnhancementDisabled;
    }

    @NotNull
    public final TripItinBuilderPreferences copy(boolean aiEnhancementDisabled) {
        return new TripItinBuilderPreferences(aiEnhancementDisabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TripItinBuilderPreferences) && this.aiEnhancementDisabled == ((TripItinBuilderPreferences) other).aiEnhancementDisabled;
    }

    public final boolean getAiEnhancementDisabled() {
        return this.aiEnhancementDisabled;
    }

    public int hashCode() {
        return Boolean.hashCode(this.aiEnhancementDisabled);
    }

    @NotNull
    public String toString() {
        return "TripItinBuilderPreferences(aiEnhancementDisabled=" + this.aiEnhancementDisabled + ")";
    }

    public TripItinBuilderPreferences(boolean z14) {
        this.aiEnhancementDisabled = z14;
    }
}
