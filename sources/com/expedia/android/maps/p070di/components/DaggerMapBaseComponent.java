package com.expedia.android.maps.p070di.components;

import android.content.Context;
import com.expedia.android.maps.p070di.components.MapBaseComponent;
import yr3.C86010f;

/* loaded from: classes3.dex */
public final class DaggerMapBaseComponent {

    public static final class Builder implements MapBaseComponent.Builder {
        private Context bindContext;

        @Override // com.expedia.android.maps.di.components.MapBaseComponent.Builder
        public MapBaseComponent build() {
            C86010f.m270118a(this.bindContext, Context.class);
            return new MapBaseComponentImpl(this.bindContext);
        }

        private Builder() {
        }

        @Override // com.expedia.android.maps.di.components.MapBaseComponent.Builder
        public Builder bindContext(Context context) {
            this.bindContext = (Context) C86010f.m270119b(context);
            return this;
        }
    }

    public static final class MapBaseComponentImpl implements MapBaseComponent {
        private final MapBaseComponentImpl mapBaseComponentImpl;

        private MapBaseComponentImpl(Context context) {
            this.mapBaseComponentImpl = this;
        }
    }

    private DaggerMapBaseComponent() {
    }

    public static MapBaseComponent.Builder builder() {
        return new Builder();
    }
}
