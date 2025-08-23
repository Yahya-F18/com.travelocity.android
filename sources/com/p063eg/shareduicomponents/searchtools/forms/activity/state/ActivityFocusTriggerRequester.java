package com.p063eg.shareduicomponents.searchtools.forms.activity.state;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityFocusTriggerRequester.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0010J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/activity/state/ActivityFocusTriggerRequester;", "Landroid/os/Parcelable;", "", "shouldFocus", "", "id", "<init>", "(ZJ)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "e", "J", "getId", "()J", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ActivityFocusTriggerRequester implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ActivityFocusTriggerRequester> CREATOR = new C9455a();

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean shouldFocus;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final long id;

    /* compiled from: ActivityFocusTriggerRequester.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.searchtools.forms.activity.state.ActivityFocusTriggerRequester$a */
    public static final class C9455a implements Parcelable.Creator<ActivityFocusTriggerRequester> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ActivityFocusTriggerRequester createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ActivityFocusTriggerRequester(parcel.readInt() != 0, parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ActivityFocusTriggerRequester[] newArray(int i14) {
            return new ActivityFocusTriggerRequester[i14];
        }
    }

    public ActivityFocusTriggerRequester(boolean z14, long j14) {
        this.shouldFocus = z14;
        this.id = j14;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getShouldFocus() {
        return this.shouldFocus;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityFocusTriggerRequester)) {
            return false;
        }
        ActivityFocusTriggerRequester activityFocusTriggerRequester = (ActivityFocusTriggerRequester) other;
        return this.shouldFocus == activityFocusTriggerRequester.shouldFocus && this.id == activityFocusTriggerRequester.id;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.shouldFocus) * 31) + Long.hashCode(this.id);
    }

    @NotNull
    public String toString() {
        return "ActivityFocusTriggerRequester(shouldFocus=" + this.shouldFocus + ", id=" + this.id + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.shouldFocus ? 1 : 0);
        dest.writeLong(this.id);
    }

    public /* synthetic */ ActivityFocusTriggerRequester(boolean z14, long j14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, (i14 & 2) != 0 ? Random.INSTANCE.mo123909g() : j14);
    }
}
