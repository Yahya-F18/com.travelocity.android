package com.expedia.bookings.launch.profilecompleteness;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56354o;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66281s2;

/* compiled from: ProfileCompletenessPayloadData.kt */
@kotlin.Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002$#B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u001f\u0012\u0004\b!\u0010\"\u001a\u0004\b \u0010\u0015¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/launch/profilecompleteness/Form;", "", "", "shortFieldName", "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$project_travelocityRelease", "(Lcom/expedia/bookings/launch/profilecompleteness/Form;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/expedia/bookings/launch/profilecompleteness/Form;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getShortFieldName", "getShortFieldName$annotations", "()V", "Companion", "$serializer", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class Form {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String shortFieldName;

    /* compiled from: ProfileCompletenessPayloadData.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/launch/profilecompleteness/Form$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/launch/profilecompleteness/Form;", "serializer", "()Lnw3/d;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<Form> serializer() {
            return Form$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Form() {
        this((String) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ Form copy$default(Form form, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = form.shortFieldName;
        }
        return form.copy(str);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$project_travelocityRelease(Form self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        if (!output.mo196960F(serialDesc, 0) && Intrinsics.m123810e(self.shortFieldName, ProfileCompletenessPayloadDataKt.SHORT_FIELD_NAME)) {
            return;
        }
        output.mo196984w(serialDesc, 0, self.shortFieldName);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getShortFieldName() {
        return this.shortFieldName;
    }

    @NotNull
    public final Form copy(@NotNull String shortFieldName) {
        Intrinsics.checkNotNullParameter(shortFieldName, "shortFieldName");
        return new Form(shortFieldName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Form) && Intrinsics.m123810e(this.shortFieldName, ((Form) other).shortFieldName);
    }

    @NotNull
    public final String getShortFieldName() {
        return this.shortFieldName;
    }

    public int hashCode() {
        return this.shortFieldName.hashCode();
    }

    @NotNull
    public String toString() {
        return "Form(shortFieldName=" + this.shortFieldName + ")";
    }

    public /* synthetic */ Form(int i14, String str, C66281s2 c66281s2) {
        if ((i14 & 1) == 0) {
            this.shortFieldName = ProfileCompletenessPayloadDataKt.SHORT_FIELD_NAME;
        } else {
            this.shortFieldName = str;
        }
    }

    public Form(@NotNull String shortFieldName) {
        Intrinsics.checkNotNullParameter(shortFieldName, "shortFieldName");
        this.shortFieldName = shortFieldName;
    }

    public /* synthetic */ Form(String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? ProfileCompletenessPayloadDataKt.SHORT_FIELD_NAME : str);
    }

    @InterfaceC56354o("short_field_name")
    public static /* synthetic */ void getShortFieldName$annotations() {
    }
}
