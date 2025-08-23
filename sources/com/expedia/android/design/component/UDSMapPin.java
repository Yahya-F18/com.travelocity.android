package com.expedia.android.design.component;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.expedia.android.design.C9671R;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSMapPin.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSMapPin;", "", "context", "Landroid/content/Context;", "pinType", "Lcom/expedia/android/design/component/UDSMapPin$Type;", "pinState", "Lcom/expedia/android/design/component/UDSMapPin$State;", "pinIconResId", "", "pinText", "", "<init>", "(Landroid/content/Context;Lcom/expedia/android/design/component/UDSMapPin$Type;Lcom/expedia/android/design/component/UDSMapPin$State;ILjava/lang/String;)V", "layoutContainer", "Landroid/view/View;", "getBitmapDescriptor", "Lcom/google/android/gms/maps/model/BitmapDescriptor;", "getBitmap", "Landroid/graphics/Bitmap;", "Type", "State", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSMapPin {

    @NotNull
    private View layoutContainer;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: UDSMapPin.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSMapPin$State;", "", "containerId", "", "textViewId", "iconImageViewId", "<init>", "(Ljava/lang/String;IIII)V", "getContainerId", "()I", "getTextViewId", "getIconImageViewId", OneKeyLoyaltyFragment.DEFAULT, "SELECTED", "SAVED", "SAVED_SELECTED", "CLUSTERED", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        private final int containerId;
        private final int iconImageViewId;
        private final int textViewId;
        public static final State DEFAULT = new State(OneKeyLoyaltyFragment.DEFAULT, 0, C9671R.id.default_state_container, C9671R.id.uds_map_pin_default_text, C9671R.id.icon_image_view_default);
        public static final State SELECTED = new State("SELECTED", 1, C9671R.id.selected_state_container, C9671R.id.uds_map_pin_selected_text, C9671R.id.icon_image_view_selected);
        public static final State SAVED = new State("SAVED", 2, C9671R.id.saved_state_container, C9671R.id.uds_map_pin_saved_text, 0);
        public static final State SAVED_SELECTED = new State("SAVED_SELECTED", 3, C9671R.id.saved_selected_state_container, C9671R.id.uds_map_pin_saved_selected_text, 0);
        public static final State CLUSTERED = new State("CLUSTERED", 4, C9671R.id.clustered_state_container, C9671R.id.uds_map_pin_clustered_text, 0);

        private static final /* synthetic */ State[] $values() {
            return new State[]{DEFAULT, SELECTED, SAVED, SAVED_SELECTED, CLUSTERED};
        }

        static {
            State[] stateArr$values = $values();
            $VALUES = stateArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(stateArr$values);
        }

        private State(String str, int i14, int i15, int i16, int i17) {
            this.containerId = i15;
            this.textViewId = i16;
            this.iconImageViewId = i17;
        }

        @NotNull
        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        public final int getContainerId() {
            return this.containerId;
        }

        public final int getIconImageViewId() {
            return this.iconImageViewId;
        }

        public final int getTextViewId() {
            return this.textViewId;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: UDSMapPin.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSMapPin$Type;", "", "layout", "", "<init>", "(Ljava/lang/String;II)V", "getLayout", "()I", "PROPERTY", "POI", "TEXT", "SOLD_OUT", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        private final int layout;
        public static final Type PROPERTY = new Type("PROPERTY", 0, C9671R.layout.uds_map_pin_property);
        public static final Type POI = new Type("POI", 1, C9671R.layout.uds_map_pin_poi);
        public static final Type TEXT = new Type("TEXT", 2, C9671R.layout.uds_map_pin_text);
        public static final Type SOLD_OUT = new Type("SOLD_OUT", 3, C9671R.layout.uds_map_pin_sold_out);

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{PROPERTY, POI, TEXT, SOLD_OUT};
        }

        static {
            Type[] typeArr$values = $values();
            $VALUES = typeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(typeArr$values);
        }

        private Type(String str, int i14, int i15) {
            this.layout = i15;
        }

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        public final int getLayout() {
            return this.layout;
        }
    }

    public UDSMapPin(@NotNull Context context, @NotNull Type pinType, @NotNull State pinState, int i14, String str) {
        ImageView imageView;
        TextView textView;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pinType, "pinType");
        Intrinsics.checkNotNullParameter(pinState, "pinState");
        View viewInflate = LayoutInflater.from(context).inflate(pinType.getLayout(), (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.layoutContainer = viewInflate;
        viewInflate.findViewById(pinState.getContainerId()).setVisibility(0);
        if (pinState.getTextViewId() != 0 && (textView = (TextView) this.layoutContainer.findViewById(pinState.getTextViewId())) != null && str != null && str.length() > 0) {
            textView.setText(str);
            textView.setVisibility(0);
        }
        if (pinState.getIconImageViewId() == 0 || (imageView = (ImageView) this.layoutContainer.findViewById(pinState.getIconImageViewId())) == null || i14 == 0) {
            return;
        }
        imageView.setImageResource(i14);
        imageView.setVisibility(0);
    }

    @NotNull
    public final Bitmap getBitmap() {
        this.layoutContainer.measure(0, 0);
        View view = this.layoutContainer;
        view.layout(0, 0, view.getMeasuredWidth(), this.layoutContainer.getMeasuredHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.layoutContainer.getMeasuredWidth(), this.layoutContainer.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0, PorterDuff.Mode.SRC_IN);
        Drawable background = this.layoutContainer.getBackground();
        if (background != null) {
            background.draw(canvas);
        }
        this.layoutContainer.draw(canvas);
        return bitmapCreateBitmap;
    }

    @NotNull
    public final BitmapDescriptor getBitmapDescriptor() {
        BitmapDescriptor bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromBitmap(getBitmap());
        Intrinsics.checkNotNullExpressionValue(bitmapDescriptorFromBitmap, "fromBitmap(...)");
        return bitmapDescriptorFromBitmap;
    }

    public /* synthetic */ UDSMapPin(Context context, Type type, State state, int i14, String str, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, type, (i15 & 4) != 0 ? State.DEFAULT : state, (i15 & 8) != 0 ? 0 : i14, (i15 & 16) != 0 ? null : str);
    }
}
