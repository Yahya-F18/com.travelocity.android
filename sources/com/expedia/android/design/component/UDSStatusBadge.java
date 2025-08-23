package com.expedia.android.design.component;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import com.expedia.android.design.C9671R;
import com.expedia.offline.events.ConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.android.p064ui.components.UDSBadge;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSStatusBadge.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\fB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\r"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSStatusBadge;", "Lcom/eg/android/ui/components/UDSBadge;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "setStatus", "", "status", "Lcom/expedia/android/design/component/UDSStatusBadge$Status;", ConstantsKt.STATUS, "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class UDSStatusBadge extends UDSBadge {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: UDSStatusBadge.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSStatusBadge$Status;", "", "textColorResId", "", "drawableResId", "<init>", "(Ljava/lang/String;III)V", "getTextColorResId", "()I", "getDrawableResId", "POSITIVE", "NEGATIVE", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        private final int drawableResId;
        private final int textColorResId;
        public static final Status POSITIVE = new Status("POSITIVE", 0, C18515R.color.badge__status__positive__text_color, C9671R.drawable.uds_badge_status_positive_background);
        public static final Status NEGATIVE = new Status("NEGATIVE", 1, C18515R.color.badge__status__negative__text_color, C9671R.drawable.uds_badge_status_negative_background);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{POSITIVE, NEGATIVE};
        }

        static {
            Status[] statusArr$values = $values();
            $VALUES = statusArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(statusArr$values);
        }

        private Status(String str, int i14, int i15, int i16) {
            this.textColorResId = i15;
            this.drawableResId = i16;
        }

        @NotNull
        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        public final int getDrawableResId() {
            return this.drawableResId;
        }

        public final int getTextColorResId() {
            return this.textColorResId;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSStatusBadge(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setStatus(@NotNull Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        ColorStateList colorStateList = getContext().getColorStateList(status.getTextColorResId());
        Intrinsics.checkNotNullExpressionValue(colorStateList, "getColorStateList(...)");
        setTextColor(colorStateList);
        setIconColor(getContext().getColorStateList(status.getTextColorResId()));
        setBackgroundResource(status.getDrawableResId());
    }
}
