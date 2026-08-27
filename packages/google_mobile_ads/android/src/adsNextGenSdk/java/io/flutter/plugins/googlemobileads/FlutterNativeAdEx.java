// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
// https://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package io.flutter.plugins.googlemobileads;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/** Placeholder used to report that NativeAdEx is unavailable in the Next-Gen SDK. */
class FlutterNativeAdEx extends FlutterAd {
  private static final String NEXT_GEN_DOMAIN = "com.google.android.libraries.ads.mobile.sdk";

  @NonNull private final AdInstanceManager manager;

  static class Builder {
    @Nullable private AdInstanceManager manager;
    @Nullable private Integer id;

    Builder(Context context) {}

    Builder setManager(@NonNull AdInstanceManager manager) {
      this.manager = manager;
      return this;
    }

    Builder setAdUnitId(@NonNull String adUnitId) {
      return this;
    }

    Builder setRequest(@Nullable FlutterAdRequest request) {
      return this;
    }

    Builder setAdManagerRequest(@Nullable FlutterAdManagerAdRequest request) {
      return this;
    }

    Builder setId(int id) {
      this.id = id;
      return this;
    }

    Builder setNativeAdOptions(@Nullable FlutterNativeAdOptions nativeAdOptions) {
      return this;
    }

    Builder setFlutterAdLoader(@NonNull FlutterAdLoader flutterAdLoader) {
      return this;
    }

    FlutterNativeAdEx build() {
      if (manager == null || id == null) {
        throw new IllegalStateException("AdInstanceManager and adId cannot be null.");
      }
      return new FlutterNativeAdEx(id, manager);
    }
  }

  FlutterNativeAdEx(int adId, @NonNull AdInstanceManager manager) {
    super(adId);
    this.manager = manager;
  }

  @Override
  void load() {
    manager.onAdFailedToLoad(
        adId,
        new FlutterAd.FlutterLoadAdError(
            0,
            NEXT_GEN_DOMAIN,
            "NativeAdEx is not supported when USE_NEXT_GEN_SDK=true.",
            null));
  }

  @Override
  void dispose() {}
}
